package jp.co.smfl.second.controller;

import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpServletRequest;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.second.dto.GetDataFromOtsukaReqDto;
import jp.co.smfl.second.service.GetDataFromOtsukaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 大塚商会与信依頼データ取込APIコントローラクラス
 */
@Slf4j
@RestController
@RequestMapping("/api/secondapi")
@RequiredArgsConstructor
public class GetDataFromOtsukaController {

    private final GetDataFromOtsukaService getDataFromOtsukaService;
    private final ObjectMapper objectMapper;

    /**
     * 大塚商会からの与信依頼フォームデータを受信しHTML応答を返却する
     * @param request HTTPリクエスト
     * @return Windows-31J形式のHTMLレスポンス
     */
    @PostMapping(
        value = "/ediOtsuka.do",
        consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE,
        produces = "text/html; charset=Windows-31J"
    )
    public ResponseEntity<String> getDataFromOtsuka(HttpServletRequest request) {
        try {
            // クライアントIPアドレスを抽出する
            String clientIp = extractClientIp(request);

            // Content-Typeから文字コードを判定してフォーム電文をデコードする
            String contentType = request.getHeader("Content-Type");
            String encoding = extractCharsetFromContentType(contentType);
            Charset requestCharset = resolveCharset(encoding);
            byte[] rawBytes = request.getInputStream().readAllBytes();
            String rawFormBody = new String(rawBytes, StandardCharsets.ISO_8859_1);
            Map<String, String> formMap = parseFormUrlEncoded(rawFormBody, requestCharset);

            // フォームデータをJSON文字列経由でDTOへ変換する
            String jsonPayload = objectMapper.writeValueAsString(formMap);
            log.info("Step 3 [Form -> JSON]: {}", jsonPayload);
            GetDataFromOtsukaReqDto reqDto = objectMapper.readValue(jsonPayload, GetDataFromOtsukaReqDto.class);

            // 業務サービスを呼び出し応答用JavaScriptを取得する
            String responseScript = getDataFromOtsukaService.executeOtsukaIntake(reqDto, clientIp);
            return ResponseEntity.ok()
                    .contentType(new MediaType("text", "html", SystemConstant.WINDOWS_31J))
                    .body(buildOtsukaHtmlResponse(responseScript));

        } catch (Exception e) {
            log.error("GetDataFromOtsukaController unexpected error.", e);
            return ResponseEntity.ok()
                    .contentType(new MediaType("text", "html", SystemConstant.WINDOWS_31J))
                    .body(buildOtsukaHtmlResponse(""));
        }
    }

    /**
     * リクエストヘッダまたは接続元からクライアントIPアドレスを取得する
     * @param request HTTPリクエスト
     * @return クライアントIPアドレス
     */
    private String extractClientIp(HttpServletRequest request) {
        String forwardedFor = request.getHeader("X-Forwarded-For");
        if (StringUtils.hasText(forwardedFor)) {
            return forwardedFor;
        }
        return request.getRemoteAddr();
    }

    /**
     * Content-Typeヘッダからcharset指定値を抽出する
     * @param contentType Content-Typeヘッダ値
     * @return 文字コード名
     */
    private String extractCharsetFromContentType(String contentType) {
        if (!StringUtils.hasText(contentType)) {
            return null;
        }
        for (String part : contentType.split(";")) {
            String trimmed = part.trim();
            if (trimmed.toLowerCase(Locale.ROOT).startsWith("charset=")) {
                return trimmed.substring("charset=".length()).trim().replace("\"", "");
            }
        }
        return null;
    }

    /**
     * 指定文字コード名からCharsetを解決する（未指定時はWindows-31J）
     * @param encoding 文字コード名
     * @return Charsetインスタンス
     */
    private Charset resolveCharset(String encoding) {
        if (StringUtils.hasText(encoding)) {
            try {
                return Charset.forName(encoding);
            } catch (Exception ignored) {
                log.warn("Unsupported charset={}, falling back to Windows-31J", encoding);
            }
        }
        return SystemConstant.WINDOWS_31J;
    }

    /**
     * URLエンコードされたフォーム本文をMapへ変換する
     * @param rawBody フォーム本文文字列
     * @param charset 文字コード
     * @return パラメータMap
     */
    private Map<String, String> parseFormUrlEncoded(String rawBody, Charset charset) {
        Map<String, String> result = new LinkedHashMap<>();
        if (rawBody == null || rawBody.isEmpty()) {
            return result;
        }
        for (String pair : rawBody.split("&")) {
            int idx = pair.indexOf('=');
            if (idx > 0) {
                String key = URLDecoder.decode(pair.substring(0, idx), charset);
                String value = URLDecoder.decode(pair.substring(idx + 1), charset);
                result.put(key, value);
            } else if (!pair.isEmpty()) {
                result.put(URLDecoder.decode(pair, charset), "");
            }
        }
        return result;
    }

    /**
     * 応答用JavaScriptを実行してウィンドウを閉じるHTML文字列を生成する
     * @param responseScript 応答用JavaScript
     * @return HTML文字列
     */
    private String buildOtsukaHtmlResponse(String responseScript) {
        String scriptBlock = StringUtils.hasText(responseScript)
                ? responseScript + "\n        "
                : "";
        return "<!DOCTYPE html>\n"
                + "<html lang=\"ja\">\n"
                + "<head>\n"
                + "    <meta charset=\"Windows-31J\">\n"
                + "    <title>大塚へSECOND PLUS受信結果返信</title>\n"
                + "</head>\n"
                + "<body>\n"
                + "    <script type=\"text/javascript\">\n"
                + "        " + scriptBlock + "window.close();\n"
                + "    </script>\n"
                + "    <table align=\"center\">\n"
                + "        <tr>\n"
                + "            <td width=\"100%\">大塚へSECOND PLUS受信結果返信中です</td>\n"
                + "        </tr>\n"
                + "    </table>\n"
                + "</body>\n"
                + "</html>";
    }
}
