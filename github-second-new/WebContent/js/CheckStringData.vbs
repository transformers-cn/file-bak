'***********************************************************
'
' File Name:		CheckStringData.vbs
'
' Created:			2003/12/03
' Original Author:	Takafumi Murakami(Accenture)
'
'-----------------------------------------------------------
' MODIFICATION HISTORY
'-----------------------------------------------------------
' When			Who					Why
'-----------------------------------------------------------
'2004/01/16		Kazuma Tsurusaki	AS/400 新基盤対応
'2004/04/30		Tomokazu Ishizaki	半角"を使用不可の文字に変更する
'
'***********************************************************

' CheckStringData のデバッグ出力制御用フラグ
Private CSD_DEBUG_FLAG
CSD_DEBUG_FLAG = false

' 文字種ブロックを示す定数
Public Const CSD_CHAR_BLOCK_DOUBLE_ASCII_SYMBOL				= &H10000&	' 全角記号（ASCII）
Public Const CSD_CHAR_BLOCK_DOUBLE_CONVERTIBLE_SYMBOL		= &H08000&	' 全角記号（半角変換可能）
Public Const CSD_CHAR_BLOCK_DOUBLE_UNCONVERTIBLE_SYMBOL	= &H04000&	' 全角記号（半角変換不可）
Public Const CSD_CHAR_BLOCK_DOUBLE_DIGIT							= &H02000&	' 全角数字
Public Const CSD_CHAR_BLOCK_DOUBLE_ALPHABET_LOWERCASE		= &H01000&	' 全角英字小文字
Public Const CSD_CHAR_BLOCK_DOUBLE_ALPHABET_UPPERCASE		= &H00800&	' 全角英字大文字
Public Const CSD_CHAR_BLOCK_DOUBLE_HIRAGANA					= &H00400&	' 全角ひらがな
Public Const CSD_CHAR_BLOCK_DOUBLE_KATAKANA					= &H00200&	' 全角カタカナ
Public Const CSD_CHAR_BLOCK_DOUBLE_LEVEL1_KANJI					= &H00100&	' 第一水準漢字
Public Const CSD_CHAR_BLOCK_DOUBLE_LEVEL2_KANJI					= &H00080&	' 第ニ水準漢字
Public Const CSD_CHAR_BLOCK_DOUBLE_ETC							= &H00040&	' その他
Public Const CSD_CHAR_BLOCK_SINGLE_SYMBOL						= &H00020&	' 半角記号
Public Const CSD_CHAR_BLOCK_SINGLE_DIGIT							= &H00010&	' 半角数字
Public Const CSD_CHAR_BLOCK_SINGLE_ALPHABET_LOWERCASE		= &H00008&	' 半角英字小文字
Public Const CSD_CHAR_BLOCK_SINGLE_ALPHABET_UPPERCASE		= &H00004&	' 半角英字大文字
Public Const CSD_CHAR_BLOCK_SINGLE_JAPANESE_SYMBOL			= &H00002&	' 半角カタカナ記号
Public Const CSD_CHAR_BLOCK_SINGLE_KATAKANA						= &H00001&	' 半角カタカナ


' 複数の文字種ブロックをまとめて示す定数
Public Const CSD_CHAR_BLOCK_ALL										= &H1FFFF&	' 全文字ブロック

' 2004/01/16 Modified by Kazuma Tsurusaki -Start-
' 全角文字種ブロックから「その他」を削除
'Public Const CSD_CHAR_BLOCK_DOUBLE								= &H1FFC0&	' 全角
Public Const CSD_CHAR_BLOCK_DOUBLE									= &H1FF80&	' 全角
' 半角文字種ブロックから「半角英字小文字」を削除
'Public Const CSD_CHAR_BLOCK_HALF									= &H0003F&	' 半角
Public Const CSD_CHAR_BLOCK_HALF									= &H00037&		' 半角（半角英字大文字、半角数字、半角記号、半角カナ）
' 半角文字種ブロックデフォルトに「半角英字小文字」を加えたものを追加
Public Const CSD_CHAR_BLOCK_HALF_ALL								= &H0003F&	' 半角（半角英字大文字、半角英字小文字、半角数字、半角記号、半角カナ）
' 半角文字種ブロックデフォルトに「半角英字小文字」を加え「半角カタカナ」、「半角カタカナ記号」を削除
Public Const CSD_CHAR_BLOCK_HALF_NO_KANA							= &H0003C&	' 半角（半角英字大文字、半角英字小文字、半角数字、半角記号）
' 2004/01/16 Modified by Kazuma Tsurusaki -End-

Public Const CSD_CHAR_BLOCK_HALF_CONVERTIBLE					= &H1BA3F&	' 半角（変換可能文字）
Public Const CSD_CHAR_BLOCK_NUMERIC								= &H02010&	' 数字
Public Const CSD_CHAR_BLOCK_ALPHA_NUMERIC						= &H0381C&	' 英数字（英小文字含む）
Public Const CSD_CHAR_BLOCK_KANA_NAME							= &H18200&	' カタカナ（氏名）
Public Const CSD_CHAR_BLOCK_KANA_ADDRESS						= &H1BA00&	' カタカナ（住所）
Public Const CSD_CHAR_BLOCK_ZIP_CODE_PHONE_NUMBER				= &H12030&	' 郵便番号・電話番号
Public Const CSD_CHAR_BLOCK_EMAIL_ADDRESS						= &H1383C&	' Ｅ－Ｍａｉｌ Ａｄｄｒｅｓｓ
Public Const CSD_CHAR_BLOCK_REPORT_TEXT							= &H1BA00&	' 通信欄


' 文字ブロックの開始コード
dim CSD_CHAR_BLOCK_FIRST_CODE(16)
' -start- modified by Takafumi Murakami
'CSD_CHAR_BLOCK_FIRST_CODE( 0) = array( &H8140&, &H8143&, &H8146&, &H814D&, &H814F&, &H815E&, &H8162&, &H8166&, _
'									   &H8168&, &H816D&, &H817B&, &H8181&, &H8183&, &H818F&, &H8193&  )				' 全角記号（ＡＳＣＩＩ）
CSD_CHAR_BLOCK_FIRST_CODE( 0) = array( &H8140&, &H8143&, &H8146&, &H8150&, &H815E&, &H8166&, &H8168&, &H817B&, _
									   &H8181&, &H8183&, &H818F&, &H8193&)											' 全角記号（ＡＳＣＩＩ）
' -end- modified by Takafumi Murakami
CSD_CHAR_BLOCK_FIRST_CODE( 1) = array( &H8141&, &H8145&, &H814A&, &H815B&, &H8175&  )								' 全角記号（半角変換可能）

' 2004/01/16 Modified by Kazuma Tsurusaki -Start-
' ギリシャ文字、ロシア文字、罫線素片、「■」を追加
' -start- modified by Takafumi Murakami
'CSD_CHAR_BLOCK_FIRST_CODE( 2) = array( &H814C&, &H814E&, &H8152&, &H815C&, &H815F&, &H8163&, &H8167&, &H816B&, _
'									   &H8171&, &H8177&, &H817D&, &H8180&, &H8182&, &H8185&, &H8191&, &H8198&, _
'									   &H81A2&, &H81B8&, &H81C8&, &H81DA&, &H81F0&, &H81FC&  )						' 全角記号（半角変換不可）
'CSD_CHAR_BLOCK_FIRST_CODE( 2) = array( &H8149&, &H814C&, &H8152&, &H815C&, &H815F&, &H8167&, &H816B&, &H8177&, _
'									   &H817D&, &H8180&, &H8182&, &H8185&, &H8191&, &H8198&, &H81A2&, &H81B8&, _
'									   &H81C8&, &H81DA&, &H81F0&, &H81FC&)
' -end- modified by Takafumi Murakami
CSD_CHAR_BLOCK_FIRST_CODE( 2) = array( &H8149&, &H814C&, &H8152&, &H815C&, &H815F&, &H8167&, &H816B&, &H8177&, _
									   &H817D&, &H8180&, &H8182&, &H8185&, &H8191&, &H8198&, &H81B8&, _
									   &H81C8&, &H81DA&, &H81F0&, &H81FC&, &H839F&, &H83BF&, &H8440&, &H8470&, &H8480&, &H849F&)
' 2004/01/16 Modified by Kazuma Tsurusaki -End-

CSD_CHAR_BLOCK_FIRST_CODE( 3) = array( &H824F& )																	' 全角数字
CSD_CHAR_BLOCK_FIRST_CODE( 4) = array( &H8281& )																	' 全角英字小文字
CSD_CHAR_BLOCK_FIRST_CODE( 5) = array( &H8260& )																	' 全角英字大文字
CSD_CHAR_BLOCK_FIRST_CODE( 6) = array( &H829F& )																	' 全角ひらがな
CSD_CHAR_BLOCK_FIRST_CODE( 7) = array( &H8340&, &H8380& )															' 全角カタカナ
CSD_CHAR_BLOCK_FIRST_CODE( 8) = array( &H889F&, &H8940&, &H8980&, &H8A40&, &H8A80&, &H8B40&, &H8B80&, &H8C40&, _
									   &H8C80&, &H8D40&, &H8D80&, &H8E40&, &H8E80&, &H8F40&, &H8F80&, &H9040&, _
									   &H9080&, &H9140&, &H9180&, &H9240&, &H9280&, &H9340&, &H9380&, &H9440&, _
									   &H9480&, &H9540&, &H9580&, &H9640&, &H9680&, &H9740&, &H9780&, &H9840& )		' 第一水準漢字
CSD_CHAR_BLOCK_FIRST_CODE( 9) = array( &H989F&, &H9940&, &H9980&, &H9A40&, &H9A80&, &H9B40&, &H9B80&, &H9C40&, _
									   &H9C80&, &H9D40&, &H9D80&, &H9E40&, &H9E80&, &H9F40&, &H9F80&, &HE040&, _
									   &HE080&, &HE140&, &HE180&, &HE240&, &HE280&, &HE340&, &HE380&, &HE440&, _
									   &HE480&, &HE540&, &HE580&, &HE640&, &HE680&, &HE740&, &HE780&, &HE840&, _
									   &HE880&, &HE940&, &HE980&, &HEA40&, &HEA80& )								' 第ニ水準漢字
CSD_CHAR_BLOCK_FIRST_CODE(10) = array( &HED40&, &HED80&, &HEE40&, &HEE80& )											' その他

' 2004/01/15 Modified by Kazuma Tsurusaki -Start-
' 「!」、「|」を追加し「~」を削除
' -start- modified by Takafumi Murakami
'CSD_CHAR_BLOCK_FIRST_CODE(11) = array( &H0020&, &H003A&, &H005B&, &H007B& )											' 半角記号
'CSD_CHAR_BLOCK_FIRST_CODE(11) = array( &H0020&, &H0022&, &H003A&, &H005C&, &H005F&, &H007E&)
CSD_CHAR_BLOCK_FIRST_CODE(11) = array( &H0020&, &H0023&, &H003A&, &H005C&, &H005F&, &H007C&)
' -end- modified by Takafumi Murakami
' 2004/01/15 Modified by Kazuma Tsurusaki -End-

CSD_CHAR_BLOCK_FIRST_CODE(12) = array( &H0030& )																	' 半角数字
CSD_CHAR_BLOCK_FIRST_CODE(13) = array( &H0061& )																	' 半角英字小文字
CSD_CHAR_BLOCK_FIRST_CODE(14) = array( &H0041& )																	' 半角英字大文字

' 2004/01/15 Modified by Kazuma Tsurusaki -Start-
' 「｡」、「｢」、「｣」、「､」、「･」を削除
'CSD_CHAR_BLOCK_FIRST_CODE(15) = array( &H00A1, &H00DE& )															' 半角カタカナ記号
CSD_CHAR_BLOCK_FIRST_CODE(15) = array( &H00DE& )
' 2004/01/15 Modified by Kazuma Tsurusaki -End-

' 2004/03/10 Mofified by Hideki Yakushinji -Start-
' 2004/01/15 Modified by Kazuma Tsurusaki -Start-
' ↓旧基盤に「ｦ」「ｧ」「ｨ」ｩ「ｪ」「ｫ」「ｬ」「ｭ」「ｮ」「ｯ」「ｰ」を適用する 2004/03/10 Yakushinji
' 旧基盤に対応し「ｦ」「ｧ」「ｨ」ｩ「ｪ」「ｫ」「ｬ」「ｭ」「ｮ」「ｯ」「ｰ」を削除 2004/01/15 Tsurusaki

' 2004/06/28  Modified by Gao Jian CR案件AE04D013　-Start-

'CSD_CHAR_BLOCK_FIRST_CODE(16) = array( &H00A6& )																	' 半角カタカナ

CSD_CHAR_BLOCK_FIRST_CODE(16) = array( &H00A5& )																	' 半角カタカナ

' 2004/06/28  Modified by Gao Jian CR案件AE04D013　-End-

'CSD_CHAR_BLOCK_FIRST_CODE(16) = array( &H00B1& )
' 2004/01/15 Modified by Kazuma Tsurusaki -End-
' 2004/03/10 Mofified by Hideki Yakushinji -End-

' 文字ブロックの終了コード
dim CSD_CHAR_BLOCK_LAST_CODE(16)
' -start- modified by Takafumi Murakami
'CSD_CHAR_BLOCK_LAST_CODE( 0) = array( &H8140&, &H8144&, &H8149&, &H814D&, &H8151&, &H815E&, &H8162&, &H8166&, _
'									  &H816A&, &H8170&, &H817C&, &H8181&, &H8184&, &H8190&, &H8197& )				' 全角記号（ＡＳＣＩＩ）
CSD_CHAR_BLOCK_LAST_CODE( 0) = array( &H8140&, &H8144&, &H8148&, &H8151&, &H815E&, &H8166&, &H816A&, &H817C&, _
									  &H8181&, &H8184&, &H8190&, &H8197&)
' -end- modified by Takafumi Murakami
CSD_CHAR_BLOCK_LAST_CODE( 1) = array( &H8142&, &H8145&, &H814B&, &H815B&, &H8176& )									' 全角記号（半角変換可能）

' 2004/01/16 Modifed by Kazuma Tsurusaki -Start-
' ギリシャ文字、ロシア文字、罫線素片、「■」を追加
' -start- modified by Takafumi Murakami
'CSD_CHAR_BLOCK_LAST_CODE( 2) = array( &H814C&, &H814E&, &H815A&, &H815D&, &H8161&, &H8165&, &H8167&, &H816C&, _
'									  &H8174&, &H817A&, &H817E&, &H8180&, &H8182&, &H818E&, &H8192&, &H81A0&, _
'									  &H81AC&, &H81BF&, &H81CE&, &H81E8&, &H81F7&, &H81FC& )						' 全角記号（半角変換不可）
'CSD_CHAR_BLOCK_LAST_CODE( 2) = array( &H8149&, &H814F&, &H815A&, &H815D&, &H8165&, &H8167&, &H8174&, &H817A&, _
'									  &H817E&, &H8180&, &H8182&, &H818E&, &H8192&, &H81A0&, &H81AC&, &H81BF&, _
'									  &H81CE&, &H81E8&, &H81F7&, &H81FC&)
' -end- modified by Takafumi Murakami
CSD_CHAR_BLOCK_LAST_CODE( 2) = array( &H8149&, &H814F&, &H815A&, &H815D&, &H8165&, &H8167&, &H8174&, &H817A&, _
									  &H817E&, &H8180&, &H8182&, &H818E&, &H8192&, &H81AC&, &H81BF&, _
									  &H81CE&, &H81E8&, &H81F7&, &H81FC&, &H83B6&, &H83D6&, &H8460&, &H847E&, &H8491&, &H84BE&)
'2004/01/16 Kazuma Tsurusaki -End-

CSD_CHAR_BLOCK_LAST_CODE( 3) = array( &H8258& )																		' 全角数字
CSD_CHAR_BLOCK_LAST_CODE( 4) = array( &H829A& )																		' 全角英字小文字
CSD_CHAR_BLOCK_LAST_CODE( 5) = array( &H8279& )																		' 全角英字大文字
CSD_CHAR_BLOCK_LAST_CODE( 6) = array( &H82F1& )																		' 全角ひらがな
CSD_CHAR_BLOCK_LAST_CODE( 7) = array( &H837E&, &H8396& )															' 全角カタカナ
CSD_CHAR_BLOCK_LAST_CODE( 8) = array( &H88FC&, &H897E&, &H89FC&, &H8A7E&, &H8AFC&, &H8B7E&, &H8BFC&, &H8C7E&, _ 
									  &H8CFC&, &H8D7E&, &H8DFC&, &H8E7E&, &H8EFC&, &H8F7E&, &H8FFC&, &H907E&, _ 
									  &H90FC&, &H917E&, &H91FC&, &H927E&, &H92FC&, &H937E&, &H93FC&, &H947E&, _ 
									  &H94FC&, &H957E&, &H95FC&, &H967E&, &H96FC&, &H977E&, &H97FC&, &H9872& )		' 第一水準漢字

' 2004/01/16 Modified by Kazuma Tsurusaki -Start-
' 第二水準漢字「凜」「熙」を追加	&HEAA2&を&HEAA4&へ修正
'CSD_CHAR_BLOCK_LAST_CODE( 9) = array( &H98FC&, &H997E&, &H99FC&, &H9A7E&, &H9AFC&, &H9B7E&, &H9BFC&, &H9C7E&, _
'									  &H9CFC&, &H9D7E&, &H9DFC&, &H9E7E&, &H9EFC&, &H9F7E&, &H9FFC&, &HE07E&, _
'									  &HE0FC&, &HE17E&, &HE1FC&, &HE27E&, &HE2FC&, &HE37E&, &HE3FC&, &HE47E&, _
'									  &HE4FC&, &HE57E&, &HE5FC&, &HE67E&, &HE6FC&, &HE77E&, &HE7FC&, &HE87E&, _
'									  &HE8FC&, &HE97E&, &HE9FC&, &HEA7E&, &HEAA2& )									' 第ニ水準漢字
CSD_CHAR_BLOCK_LAST_CODE( 9) = array( &H98FC&, &H997E&, &H99FC&, &H9A7E&, &H9AFC&, &H9B7E&, &H9BFC&, &H9C7E&, _
									  &H9CFC&, &H9D7E&, &H9DFC&, &H9E7E&, &H9EFC&, &H9F7E&, &H9FFC&, &HE07E&, _
									  &HE0FC&, &HE17E&, &HE1FC&, &HE27E&, &HE2FC&, &HE37E&, &HE3FC&, &HE47E&, _
									  &HE4FC&, &HE57E&, &HE5FC&, &HE67E&, &HE6FC&, &HE77E&, &HE7FC&, &HE87E&, _
									  &HE8FC&, &HE97E&, &HE9FC&, &HEA7E&, &HEAA4& )									' 第ニ水準漢字
' 2004/01/16 Modified by Kazuma Tsurusaki -End-

CSD_CHAR_BLOCK_LAST_CODE(10) = array( &HED7E&, &HEDFC&, &HEE7E&, &HEEEC& )											' その他

' 2004/01/15 Modified by Kazuma Tsurusaki -Start-
' 「!」、「|」を追加し「~」を削除
' -start- modified by Takafumi Murakami
'CSD_CHAR_BLOCK_LAST_CODE(11) = array( &H002F&, &H0040&, &H0060&, &H007E& )											' 半角記号
'CSD_CHAR_BLOCK_LAST_CODE(11) = array( &H0020&, &H002F&, &H0040&, &H005C&, &H005F&, &H007E&)
CSD_CHAR_BLOCK_LAST_CODE(11) = array( &H0021&, &H002F&, &H0040&, &H005C&, &H005F&, &H007C&)
' -end- modified by Takafumi Murakami
' 2004/01/15 Modified by Kazuma Tsurusaki -End-

CSD_CHAR_BLOCK_LAST_CODE(12) = array( &H0039& )																		' 半角数字
CSD_CHAR_BLOCK_LAST_CODE(13) = array( &H007A& )																		' 半角英字小文字
CSD_CHAR_BLOCK_LAST_CODE(14) = array( &H005A& )																		' 半角英字大文字


' 2004/01/15 Modified by Kazuma Tsurusaki -Start-
' 「｡」、「｢」、「｣」、「､」、「･」を削除
'CSD_CHAR_BLOCK_LAST_CODE(15) = array( &H00A5&, &H00DF& )															' 半角カタカナ記号
CSD_CHAR_BLOCK_LAST_CODE(15) = array( &H00DF& )

CSD_CHAR_BLOCK_LAST_CODE(16) = array( &H00DD& )																		' 半角カタカナ

' 文字ブロックのデバッグ用名称
Private CSD_CHAR_BLOCK_DEBUG_NAME
CSD_CHAR_BLOCK_DEBUG_NAME    = array( "全角記号（ＡＳＣＩＩ）", "全角記号（半角変換可能）", "全角記号全角記号（半角変換不可）", "全角数字", "全角英字小文字", "全角英字大文字", "全角ひらがな", "全角カタカナ", "第一水準漢字", "第二水準漢字", "その他", _
									  "半角記号", "半角数字", "半角英字小文字", "半角英字大文字", "半角カタカナ記号", "半角カタカナ" )

function CheckStringData(word, block)

	dim ret
	ret = true

	if CSD_DEBUG_FLAG then
		msgbox("チェックする文字列 : " & word & " (走査対象ブロックフラグ : " & Hex(CLng(block)) & ")")

	end if

	' 与えられた文字列が空である場合はチェックしない
	' （成功ステータスを返す）
	if len(word) = 0 then
		CheckStringData = true

		exit function
	end if

	' SJIS コードに変換
	dim raw, rawDebugStr
	redim raw(len(word) - 1)


	for i = 0 to len(word) - 1
		raw(i) = CLng(asc(Mid(word, i + 1, 1)) AND &H0000FFFF&)
		rawDebugStr = rawDebugStr & hex(raw(i)) & " "
	next

	' SJIS にデコードされた文字列を表示
	if CSD_DEBUG_FLAG then
		msgbox("SJIS コード : " & rawDebugStr)
	end if

	' 一文字ずつ文字種別をチェックする
	dim i
	i = 0

	while i <= UBound(raw) and ret = true
		dim code
		code = CLng(raw(i))

		if CSD_DEBUG_FLAG then
			msgbox("文字 0x" & Hex(code) & " に対するチェックを開始")
		end if
		
		' フラグを偽にする
		ret = false

		' 各ブロックごとに与えられた文字が含まれているかチェックする
		dim j, b
		j = 0
		b = CSD_CHAR_BLOCK_DOUBLE_ASCII_SYMBOL

		while j <= ubound(CSD_CHAR_BLOCK_FIRST_CODE) and ret = false

			' 走査対象ブロックに指定されていればチェックする
			if (block and b) = b then
				' 走査対象ブロック

				for k = 0 to ubound(CSD_CHAR_BLOCK_FIRST_CODE(j))
					if CSD_CHAR_BLOCK_FIRST_CODE(j)(k) <= code _
						and code <= CSD_CHAR_BLOCK_LAST_CODE(j)(k) then

						ret = true

						if CSD_DEBUG_FLAG then
							msgbox(CSD_CHAR_BLOCK_DEBUG_NAME(j) & "です")
						end if

					end if
				next

			else
				' 非走査対象ブロック

				if CSD_DEBUG_FLAG then
					msgbox("ブロック '" & CSD_CHAR_BLOCK_DEBUG_NAME(j) & "' (" & Hex(b) & ") は、非走査対象ブロックです")
				end if
			end if

			' 次のブロックへ進む
			b = b / 2 ' ブロックを示すフラグを 1 ビット左シフト
			j = j + 1 ' ブロックを示すカウンタを 1 増加
		wend
		
		if ret = false then

			if CSD_DEBUG_FLAG then
				msgbox("走査対象ブロックに当該文字が見つかりませんでした")
			end if
		end if

		' 次の文字へ進む
		i = i + 1
	wend

	CheckStringData = ret
end function

