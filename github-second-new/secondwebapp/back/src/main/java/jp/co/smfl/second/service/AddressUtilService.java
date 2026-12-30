package jp.co.smfl.second.service;

/**
 * 概要： AddressUtilService.java (住所コード)
 * 作成者： wd802648
 * 作成日: 2026/12/11
 */
public interface AddressUtilService {
	
	/**
	 * 住所漢字でコードを取得する 0:都道府県CD 2:市区町村CD 4:大字通称CD 6:字丁目CD 9:番地以降漢字
	 * 
	 * @param session Session
	 * @param zip  郵便番号
	 * @param address  住所漢字
	 * @throws SQLException
	 */
	public String[] getAddressCodeAry(String zip, String address);
}
