package jp.co.smfl.second.dto;

public class StoreCodeDto {
	/** SESSIONからストアコード */
	private String storeCode1;
	/** 検索したストアコード */
	private String storeCode2;
	/** 戻る件数 */
	private int storeCount;

	public String getStoreCode1() {
		return storeCode1;
	}

	public void setStoreCode1(String storeCode1) {
		this.storeCode1 = storeCode1;
	}

	public String getStoreCode2() {
		return storeCode2;
	}

	public void setStoreCode2(String storeCode2) {
		this.storeCode2 = storeCode2;
	}

	public int getStoreCount() {
		return storeCount;
	}

	public void setStoreCount(int storeCount) {
		this.storeCount = storeCount;
	}
}
