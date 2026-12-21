/**
*
* File Name:C004.js (ストア検索画面)
*　　　　 
* Created: 2009/10/13
* Original Author:CHENXF(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 23:00:01 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2009/10/1		CHENXF(DHC)		新規作成
*	2.0		2012/09/10		LIYUN			GEA_SECOND改善	
**/
jQuery(function($) {

	$("#loading").remove();
	
	//入力し直す際エラー表示をリセット
	$(".validate").focus(function () {
		$(this).removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
	
	});
	
	//入力し直す際エラー表示をリセット
	$(".validate").focus(function () {
		$(this).removeClass("gesecond-error").parent().parent().find("p.gesecond-error").remove();
	
	});

	//電話番号　入力し直す際エラー表示をリセット
	$(".telValidateGroup .validate").focus(function () {
		$(".telValidateGroup .validate").removeClass("gesecond-error");
	
	});
});

/**********************************************************************
 * 関数名	：doSubmit()
 * 引数		：アクションID
 * 戻り値	：なし 
 * 機能説明	： D004Actionを呼び出す。
 **********************************************************************/
function doSubmit(flg,storeCd) {
	//エラー表示を削除
	$("p.gesecond-error").remove();
	$("body *").removeClass("gesecond-error");
	
	var buff;
	if (flg == 'SEL') {
	
		if ($("#contractorCodeVal").val() != "" && !ChkCharAlphabetAndNumerical($("#contractorCodeVal").val())) {
			$("#contractorCodeVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角英数字で入力ください。</p>');
		} else if ($("#contractorCodeVal").val().length > 6) {
			$("#contractorCodeVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">6桁以内で入力ください。</p>');
		}
		
		if ($("#contractorKanaVal").val() != "" && !$("#contractorKanaVal").val().match(/^[ !\\"#$&'()*+,-./0123456789:;=?@ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz|｡｢｣､･ｦｧｨｩｪｫｬｭｮｯｰｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜﾝﾞﾟ]+$/)) {
			$("#contractorKanaVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角カナで入力してください。</p>');
		} else if ($("#contractorKanaVal").val().length > 30) {
			$("#contractorKanaVal").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角に変換後30文字以内で入力ください。</p>');
		}
		
		$(":text").filter(".validate").each(function(){
			$(this).filter(".checkTel").each(function(){
				if (($(this).val() !== "") &&(!$(this).val().match(/^[0-9]+$/))) {
					if (!($("#contractorTelVal01,#contractorTelVal02,#contractorTelVal03").hasClass("gesecond-error"))) {
						$("#contractorTelVal01,#contractorTelVal02,#contractorTelVal03").addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力ください。</p>');
					}
				} else if ($("#contractorTelVal").val().length > 14) {
					if (!($("#contractorTelVal01,#contractorTelVal02,#contractorTelVal03").hasClass("gesecond-error"))) {
						$("#contractorTelVal01,#contractorTelVal02,#contractorTelVal03").addClass("gesecond-error").parent().append('<p class="gesecond-error">14桁以内で入力ください。</p>');
					}
				}
			});
		});
		
		//エラーの際の処理
		if($("p.gesecond-error").size() > 0){
				$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
				return false;
		} else if (checkSubmit()) {
				document.forms[0].elements["mode"].value = flg;	
				// スペースのクリア処理
				buff = fnTrimSpace(document.forms["C004Form"].elements["knjStrnam"].value);
						
				//清音処理
				buff = convertSeionZenKakuKana(buff);
				
				//全角カナから半角カナまで変換
				buff = changeZenkakuToHankaku(buff);		
		
				document.forms["C004Form"].elements["c002VO.knjStrnam"].value = buff;
				loadingWrapper();
				document.forms[0].submit();		
		}
	} else {
		document.C004Form.action = "C004.do?mode=REF&ankStrcd="+storeCd;
		document.forms["C004Form"].submit();
		
		loadingWrapper();
	}
}

function doLogOut1(){	
	document.forms[0].action = "staffMember.do?mode=LOGOUT";
	loadingWrapper();
	document.forms[0].submit();	
}

function doself1(){	
	document.forms[0].action = "C001.do";
	loadingWrapper();
	document.forms[0].submit();	
}

function setContractorTelVal(){
	document.forms["C004Form"].elements["c002VO.ankTelno"].value = 
		document.forms["C004Form"].elements["c002VO.ankTelno1"].value + "" + 
		document.forms["C004Form"].elements["c002VO.ankTelno2"].value + "" +
		document.forms["C004Form"].elements["c002VO.ankTelno3"].value;
}

// 20180525 add by ShanYi for 社内SECONDへSAMの項目表示 Start
function doAccountSreach(){	
	document.forms[0].action = "C005.do?mode=INI";
	loadingWrapper();
	document.forms[0].submit();	
}
// 20180525 add by ShanYi for 社内SECONDへSAMの項目表示 End
