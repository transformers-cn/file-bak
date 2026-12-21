package jp.co.smfl.base.util;

import java.io.*;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

import jp.co.smfl.base.constant.MessageConstant;
import jp.co.smfl.base.exception.LocalRuntimeException;

/**
 * 概要： ObjectConverterUtil.java(オブジェクトのエンコード、デコード、圧縮、解凍の処理を行うクラス。)
 * 作成者： wd807033
 * 作成日: 2026/09/20
 * 変更履歴： 
 *   2026/09/20 wd807033 新規作成
 * 
 */
public class ObjectConverterUtil {

	/**
	 * オブジェクトを圧縮してbase64形式にエンコードするメソッド。
	 *
	 * @param Serializable オブジェクト
	 * @return String エンコードされた文字列
	 */
	public static String encode(Serializable valSeri) {

		// 引数のNullオブジェクトチェック
		if (valSeri == null) {
			throw new LocalRuntimeException(MessageConstant.ERROR010, "引数がnullです。");
		}

		// オブジェクトを圧縮し、バイト配列に変換する
		byte valZip[] = zip(valSeri);

		// base64形式にencodeを行う
		char[] encodedChar = Base64.encodeFromByteToChar(valZip);
		String encodeStr = String.copyValueOf(encodedChar);

		return encodeStr;
	}

	/**
	 * エンコードされたオブジェクトをデコードし解除するメソッド。
	 *
	 * @param String エンコード文字列
	 * @return Serializable デコードされたオブジェクト
	 */
	public static Serializable decode(String valString) {

		// 引数のNullオブジェクトチェック
		if (valString == null) {
			throw new LocalRuntimeException(MessageConstant.ERROR010, "引数がNULLオブジェクトです");
		}

		// base64形式をdecode
		byte[] valByte = Base64.decodeFromCharToByte(valString.toCharArray());

		// バイト配列からバイト配列入力ストリームを作成
		ByteArrayInputStream valByteStrm = new ByteArrayInputStream(valByte);

		// バイト配列に圧縮されたオブジェクトを解凍（復元）する
		Serializable valSeri = unzip(valByteStrm);

		return valSeri;
	}

	/**
	 * オブジェクトを圧縮しバイト配列を返すメソッド。
	 *
	 * @param Serializable valSeri 圧縮用オブジェクト
	 * @return byte[] valZip 圧縮済オブジェクト
	 */
	public static byte[] zip(Serializable valSeri) {

		// 引数がnullオブジェクトのとき、LocalExceptionをthrowする
		if (valSeri == null) {
			throw new LocalRuntimeException(MessageConstant.ERROR010, "引数がnullです。");
		}

		byte[] valZip = null;

		ByteArrayOutputStream zipByteStrm = null;

		try {
			ByteArrayOutputStream valByteStrm = new ByteArrayOutputStream();
			ObjectOutputStream valObjStrm = new ObjectOutputStream((OutputStream) valByteStrm);

			/*
			 * オブジェクトvalSeriをオブジェクトストリームvalObjStrmへ書き込む オブジェクトストリームへの書き込みに失敗した場合：IOException
			 */
			valObjStrm.writeObject(valSeri);

			byte[] valByte = valByteStrm.toByteArray();
			zipByteStrm = new ByteArrayOutputStream();

			/*
			 * オブジェクトストリームを圧縮する 出力ストリームへの書き込みおよびクローズでエラーが発生した場合：IOException
			 */
			GZIPOutputStream zipObj = new GZIPOutputStream(zipByteStrm);
			zipObj.write(valByte, 0, valByte.length);
			zipObj.close();
			valZip = zipByteStrm.toByteArray();
		} catch (IOException ioe) {
			throw new LocalRuntimeException(MessageConstant.ERROR010, "例外発生メソッド：zip", ioe);
		}

		return valZip;
	}

	/**
	 * バイト配列に圧縮されたオブジェクトを解凍（復元）するメソッド。
	 * 圧縮フラグ付き圧縮済オブジェクトを解凍する場合、このメソッドを利用する前に圧縮フラグを削除する必要がある。
	 *
	 * @param ByteArrayInputStream srcStream 圧縮済オブジェクト
	 * @return Serializable valSeri 復元済オブジェクト
	 */
	public static Serializable unzip(ByteArrayInputStream srcStream) {

		// 引数がnullオブジェクトのとき、LocalExceptionをthrowする
		if (srcStream == null) {
			throw new LocalRuntimeException(MessageConstant.ERROR010, "引数がnullです。");
		}

		Serializable valSeri = null;

		try {
			GZIPInputStream zipIn = new GZIPInputStream(srcStream);

			/*
			 * オブジェクトを復元する 直列化されたオブジェクトのクラスを見つけることができない場合：ClassNotFoundException
			 * 入力ストリームの読み込みに失敗した場合：IOException
			 */
			ObjectInputStream valObjStrm = new ObjectInputStream((InputStream) zipIn);
			valSeri = (Serializable) valObjStrm.readObject();
		} catch (OptionalDataException ode) {
			throw new LocalRuntimeException(MessageConstant.ERROR010, "データ不正です。", ode);
		} catch (ClassNotFoundException cne) {
			throw new LocalRuntimeException(MessageConstant.ERROR010, "読み込みオブジェクトのクラスが見つかりません。", cne);
		} catch (IOException ioe) {
			throw new LocalRuntimeException(MessageConstant.ERROR010, "ストリームの読み込みに失敗しました。", ioe);
		}
		return valSeri;
	}
}
