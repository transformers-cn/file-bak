jQuery(function($) {
	
	
	/* ============================== ヘッダーナビゲーション ============================== */
	//グローバルメニュー開閉
	$("li#gesecond-global-menu > a").click(function(e) {
	$("div#gesecond-global-nav-area").toggleClass("gesecond-global-menu-selected").removeClass("gesecond-account-info-selected");
	e.preventDefault();
	
  	});
	
	//アカウント情報メニュー開閉
	$("li#gesecond-account-info > a").click(function(e) {
	$("div#gesecond-global-nav-area").toggleClass("gesecond-account-info-selected").removeClass("gesecond-global-menu-selected");
	e.preventDefault();
	
  	});
	
	//画面のメニュー以外をクリックした際　グローバルメニューを閉じる
	$(document).on('click', '*', function (e) {
	var target = e.target;
	var a = $('li#gesecond-global-menu *');
	if ($(target).parents('li#gesecond-global-menu')[0]) // li#gesecond-global-menuの内だったら何もしない
	return;
	$("div#gesecond-global-nav-area").removeClass("gesecond-global-menu-selected");
	});
	
	///画面のメニュー以外をクリックした際　アカウント情報メニューを閉じる
	$(document).on('click', '*', function (e) {
	var target = e.target;
	var a = $('li#gesecond-account-info *');
	if ($(target).parents('li#gesecond-account-info')[0]) // li#gesecond-account-info内だったら何もしない
	return;
	$("div#gesecond-global-nav-area").removeClass("gesecond-account-info-selected");
	});
	
	

	//グローバルメニュー内ボタンロールオーバー
	$("#gesecond-global-menu ul li img").mouseover(function() {	
	var onSrc = $(this).attr('src').replace('.png', '_o.png');
    $(this).attr('src', onSrc);
	});
	
	$("#gesecond-global-menu ul li img").mouseout(function() {
	var offSrc = $(this).attr('src').replace('_o.png', '.png');
    $(this).attr('src', offSrc);
	});
	
	//トップページボタンロールオーバー
	$("ul#gesecond-top-main-menu-list li img").mouseover(function() {	
	var onSrc = $(this).attr('src').replace('.png', '_o.png');
    $(this).attr('src', onSrc);
	});
	
	$("ul#gesecond-top-main-menu-list li img").mouseout(function() {
	var offSrc = $(this).attr('src').replace('_o.png', '.png');
    $(this).attr('src', offSrc);
	});


	/* ============================== 物件情報入力 ============================== */
	
	//物件情報入力パネル追加
	$(function(){
			   
	var infoPanelCount = 1;
    $('#gesecond-housing-info-panel-02,#gesecond-housing-info-panel-03').css({'display': 'none'});
	$('#gesecond-hide-panel-button-01').css({'display': 'none'});
	
		$('#gesecond-housing-info-area #gesecond-add-panel-button').click(function() {
	
		// パネルが5個表示でなければ下記処理
		if(infoPanelCount < 5){
			// slideUpで要素のstyleがdisplay:blockになり、slideDownになるので、条件に利用
			// 1－３の順で優先的に処理、else ifにより、１度に２個が処理されることはない。
			if($('#gesecond-housing-info-panel-01').css('display') == 'none'){				
				$('#gesecond-housing-info-panel-01').slideDown();
				$('#gesecond-housing-info-panel-01 input,#gesecond-housing-info-panel-01 select').addClass("validate");
				if($('#gesecond-housing-info-panel-01 p.gesecond-error')){
					$('#gesecond-housing-info-panel-01 input,#gesecond-housing-info-panel-01 select').removeClass("gesecond-error");
					$('#gesecond-housing-info-panel-01 p.gesecond-error').remove();
				}
			}
			else if($('#gesecond-housing-info-panel-02').css('display') == 'none'){
				$('#gesecond-housing-info-panel-02').slideDown();
				$('#gesecond-housing-info-panel-02 input,#gesecond-housing-info-panel-02 select').addClass("validate");
				if($('#gesecond-housing-info-panel-02 p.gesecond-error')){
					$('#gesecond-housing-info-panel-02 input,#gesecond-housing-info-panel-02 select').removeClass("gesecond-error");
					$('#gesecond-housing-info-panel-02 p.gesecond-error').remove();
				}
			}
			else if($('#gesecond-housing-info-panel-03').css('display') == 'none'){
				$('#gesecond-housing-info-panel-03').slideDown();
				$('#gesecond-housing-info-panel-03 input,#gesecond-housing-info-panel-03 select').addClass("validate");
				if($('#gesecond-housing-info-panel-03 p.gesecond-error')){
					$('#gesecond-housing-info-panel-03 input,#gesecond-housing-info-panel-03 select').removeClass("gesecond-error");
					$('#gesecond-housing-info-panel-03 p.gesecond-error').remove();
				}
			}
			else if($('#gesecond-housing-info-panel-04').css('display') == 'none'){
				$('#gesecond-housing-info-panel-04').slideDown();
				$('#gesecond-housing-info-panel-04 input,#gesecond-housing-info-panel-04 select').addClass("validate");
				if($('#gesecond-housing-info-panel-04 p.gesecond-error')){
					$('#gesecond-housing-info-panel-04 input,#gesecond-housing-info-panel-04 select').removeClass("gesecond-error");
					$('#gesecond-housing-info-panel-04 p.gesecond-error').remove();
				}
			}
			else if($('#gesecond-housing-info-panel-05').css('display') == 'none'){
				$('#gesecond-housing-info-panel-05').slideDown();
				$('#gesecond-housing-info-panel-05 input,#gesecond-housing-info-panel-05 select').addClass("validate");
				if($('#gesecond-housing-info-panel-05 p.gesecond-error')){
					$('#gesecond-housing-info-panel-05 input,#gesecond-housing-info-panel-05 select').removeClass("gesecond-error");
					$('#gesecond-housing-info-panel-05 p.gesecond-error').remove();
				}
			}
			
			// infoPanelCtrに'p'を渡すとインクリメント、'm'でデクリメント
			infoPanelCtr('p');
		}		
		
		});
		
		
		$('#gesecond-hide-panel-button-01').click(function() {
			if(1<infoPanelCount){
				$(this).closest(".gesecond-housing-info-panel").slideUp();
				$(this).closest(".gesecond-housing-info-panel input,.gesecond-housing-info-panel select").removeClass("validate gesecond-error");
				$('#gesecond-housing-info-panel-01 input,#gesecond-housing-info-panel-01 select').removeClass("validate gesecond-error");
				$('#gesecond-housing-info-panel-01 p.gesecond-error').remove();
				infoPanelCtr('m');
			}	
		});
		
		$('#gesecond-hide-panel-button-02').click(function() {
			if(1<infoPanelCount){
				$(this).closest(".gesecond-housing-info-panel").slideUp();
				$(this).closest(".gesecond-housing-info-panel input,.gesecond-housing-info-panel select").removeClass("validate gesecond-error");
				$('#gesecond-housing-info-panel-02 input,#gesecond-housing-info-panel-02 select').removeClass("validate gesecond-error");
				$('#gesecond-housing-info-panel-02 p.gesecond-error').remove();
				infoPanelCtr('m');
			}
		});
		
		$('#gesecond-hide-panel-button-03').click(function() {
			if(1<infoPanelCount){
				$(this).closest(".gesecond-housing-info-panel").slideUp();
				$(this).closest(".gesecond-housing-info-panel input,.gesecond-housing-info-panel select").removeClass("validate gesecond-error");
				$('#gesecond-housing-info-panel-03 input,#gesecond-housing-info-panel-03 select').removeClass("validate gesecond-error");
				$('#gesecond-housing-info-panel-03 p.gesecond-error').remove();
				infoPanelCtr('m');
				
			}
		});
		
		$('#gesecond-hide-panel-button-04').click(function() {
			if(1<infoPanelCount){
				$(this).closest(".gesecond-housing-info-panel").slideUp();
				$(this).closest(".gesecond-housing-info-panel input,.gesecond-housing-info-panel select").removeClass("validate gesecond-error");
				$('#gesecond-housing-info-panel-04 input,#gesecond-housing-info-panel-04 select').removeClass("validate gesecond-error");
				$('#gesecond-housing-info-panel-04 p.gesecond-error').remove();
				infoPanelCtr('m');
				
			}
		});
		
		$('#gesecond-hide-panel-button-05').click(function() {
			if(1<infoPanelCount){
				$(this).closest(".gesecond-housing-info-panel").slideUp();
				$(this).closest(".gesecond-housing-info-panel input,.gesecond-housing-info-panel select").removeClass("validate gesecond-error");
				$('#gesecond-housing-info-panel-05 input,#gesecond-housing-info-panel-05 select').removeClass("validate gesecond-error");
				$('#gesecond-housing-info-panel-05 p.gesecond-error').remove();
				infoPanelCtr('m');
				
			}
		});
		
		
		// パネルの個数を管理する関数
		function infoPanelCtr(in_flg){
			if(in_flg == 'p'){
				infoPanelCount++;
			}
			else if(in_flg == 'm'){
				infoPanelCount--;
			}

			// infoPanelCountが5になったら、物件追加ボタンを隠す。
			if(infoPanelCount == 5){
				$('#gesecond-add-panel-button').slideUp(200);
			}
			else{
				
				// 5以外のときは、出現。※ slideUP/Downは、styleのdisplay:none/block を切り替えている。
				// なので、出ている(slideDown後の)ときに、再度ここに入っても状態は変わらず、ちらつきなどもない。
				$('#gesecond-add-panel-button').slideDown(200);
				
				hidePanelBtnCtr();
			}
		}
		
		
		function hidePanelBtnCtr(){
			if(infoPanelCount == 1){
				$(".gesecond-basic-panel-A01").each(function(){
    				$(".gesecond-basic-panel-A01 > .gesecond-hide-panel-button").fadeOut(800);
  				});
			}
			else{
				$(".gesecond-basic-panel-A01").each(function(){
    				$(".gesecond-basic-panel-A01 > .gesecond-hide-panel-button").fadeIn(800);
  				});
			}
			
		}
		
	});
	
	

	
	//物件情報入力 住所入力エリア追加
	$(function(){
	$('#gesecond-other-address-info01').css({'display': 'none'});
	
		$('#gesecond-housing-info-panel-01 .gesecond-radio-group label').click(function() {
			
		    if ($("#gesecond-housing-info-panel-01 input.show-gesecond-other-address-info").is(":checked")) {
    		$('#gesecond-other-address-info01').slideDown();
			$('.gesecond-zip-number input,input.chkrequired,input.chkzenkakukana').addClass("validate");
			
			
    	    } else {
			$('#gesecond-other-address-info01').slideUp();
			$('.gesecond-zip-number input,input.chkrequired,input.chkzenkakukana').removeClass("validate gesecond-error");
			}
		});
	$('#gesecond-other-address-info02').css({'display': 'none'});
	
		$('#gesecond-housing-info-panel-02 .gesecond-radio-group label').click(function() {
			
		    if ($("#gesecond-housing-info-panel-02 input.show-gesecond-other-address-info").is(":checked")) {
    		$('#gesecond-other-address-info02').slideDown();
			$('.gesecond-zip-number input,input.chkrequired,input.chkzenkakukana').addClass("validate");
			
			
    	    } else {
			$('#gesecond-other-address-info02').slideUp();
			$('.gesecond-zip-number input,input.chkrequired,input.chkzenkakukana').removeClass("validate gesecond-error");
			}
		});
	$('#gesecond-other-address-info03').css({'display': 'none'});
	
		$('#gesecond-housing-info-panel-03 .gesecond-radio-group label').click(function() {
			
		    if ($("#gesecond-housing-info-panel-03 input.show-gesecond-other-address-info").is(":checked")) {
    		$('#gesecond-other-address-info03').slideDown();
			$('.gesecond-zip-number input,input.chkrequired,input.chkzenkakukana').addClass("validate");
			
			
    	    } else {
			$('#gesecond-other-address-info03').slideUp();
			$('.gesecond-zip-number input,input.chkrequired,input.chkzenkakukana').removeClass("validate gesecond-error");
			}
		});
	$('#gesecond-other-address-info04').css({'display': 'none'});
	
		$('#gesecond-housing-info-panel-04 .gesecond-radio-group label').click(function() {
			
		    if ($("#gesecond-housing-info-panel-04 input.show-gesecond-other-address-info").is(":checked")) {
    		$('#gesecond-other-address-info04').slideDown();
			$('.gesecond-zip-number input,input.chkrequired,input.chkzenkakukana').addClass("validate");
			
			
    	    } else {
			$('#gesecond-other-address-info04').slideUp();
			$('.gesecond-zip-number input,input.chkrequired,input.chkzenkakukana').removeClass("validate gesecond-error");
			}
		});
	$('#gesecond-other-address-info05').css({'display': 'none'});
	
		$('#gesecond-housing-info-panel-05 .gesecond-radio-group label').click(function() {
			
		    if ($("#gesecond-housing-info-panel-05 input.show-gesecond-other-address-info").is(":checked")) {
    		$('#gesecond-other-address-info05').slideDown();
			$('.gesecond-zip-number input,input.chkrequired,input.chkzenkakukana').addClass("validate");
			
			
    	    } else {
			$('#gesecond-other-address-info05').slideUp();
			$('.gesecond-zip-number input,input.chkrequired,input.chkzenkakukana').removeClass("validate gesecond-error");
			}
		});
	});

	
	
 /* ============================== パーツスタイル ============================== */
 

 
 //ラジオボタン　チェック/非チェック切り替え
	$(function(){
			   
	
		
	$('input.gesecond-radio').css({'opacity': '0'});
		$('.gesecond-radio-group label:not( .gesecond-inputselect )').click(function(e) {
		//もしlabel.gesecond-disabledがついていた場合スタイルを切り替えない
		if($(this).hasClass('gesecond-disabled')) {
        e.preventDefault();
    	} 
		else {

		$(this).parent().parent().parent().parent().parent().each(function() {
			$('label',this).removeClass('gesecond-checked');
		});
		$(this).addClass('gesecond-checked');
		}
		});
	});
 
 
  //ログイン　チェックボックス　チェック/非チェック切り替え
 	
	$(function(){
	$('#gesecond-log-in input.gesecond-checkbox').css({'opacity': '0'});
	
	$('#gesecond-log-in label').toggle(
		function () {
			$(this)
				.addClass('gesecond-checked')
				
		},
		function () {
			$(this)
				.removeClass('gesecond-checked')
				
		}
	);
	});
	

 
	
 
 
 
 
    //インプットエリア　フォーカス時
 	$("input.gesecond-text,textarea.gesecond-textarea").focus(function() {
 		$(this).css({'border-color':'#0071ff'});
 
  	});
	//インプットエリア　ブラー時
	$("input.gesecond-text,textarea.gesecond-textarea").blur(function() {
 		$(this).css({'border-color':'#7f9db9'});
 
  	});
	
	//金額エリア　ブラー時
	$("input.gesecond-text-money").blur(function() {
	var moneyVal = $(this).val();
	
 	var moneyCommaVal =numCommaSet(moneyVal);
	
	$(this).val(moneyCommaVal);
	
  	});


/**************************************************************
 * 関数名		：numCommaSet(value)
 * 引数 (value)	：数字
 * 戻り値    	：金額（３桁ごとにカンマが挿入されたもの）
 * 機能説明  	：入力された数字に３桁毎にカンマを挿入する。
 * 				  この関数の引数は、FORMオブジェクトではなく、value値を渡す。
 **************************************************************/
function numCommaSet(value) {

    var str = String(value);	// 入力文字列を取得
	var len = str.length;
    var ret = "";             // ワークバッファをクリア
    // レングスがゼロの場合は、即リターン
    if(len == 0) return '';
    // 文字列の最後からループ
    for(i = len - 1;i >= 0;i--) {
        // １文字を取得
        var ch = str.charAt(i);
        // カンマ？
        if(ch == ',') {
            // カンマなら次の文字のチェックへ
            continue;
        }
        // カンマでないならワークバッファへコピー
        ret = ch + ret;
    }

	value = Number(ret)+"";
//0001500768 数値変換対応 Zhaojy 2007/03/20 数値以外、コンマ編集不要
	if (isNaN(value)) {
		return ret;
	}
	len = value.length;
	if(len == 0) return '';
		
	// 文字列型に変換
    var strNum = "" + value;
	// 小数点の位置を求める
    var pos = strNum.indexOf(".");
	// 小数点が見つからなかった時
    if (pos < 0) {
		// 仮想的な小数点の位置とする
        pos = strNum.length;
    }
	// 小数点の桁と小数点より右側の文字列
    var result = strNum.substring(pos, strNum.length);
	// (10 ^ i) の位について
    for (var i = 0; i < pos; i++) {
		// (10 ^ i) の位のひとつの桁の数字
        var c = strNum.substring(pos - 1 - i, pos - 1 - i + 1);
		// 数字以外のもの(符合など)が見つかった
        if (c < "0" || c > "9") {
			// 残りを全部付加する
            result = strNum.substring(0, pos - i) + result;
            break;
        }
		// 3 桁ごと、ただし初回は除く
        if (i > 0 && i % 3 == 0) {
			// カンマを付加する
            result = "," + result;
        }
		// 数字を一桁追加する。
        result = c + result;
    }
    return result;
}

/* ============================== アカウント追加 ============================== */

$(".gesecond-add-info-check-list li div input").css({'opacity': '0'});
$("#gesecond-add-info-details .authorityCheck").click(function(e) {
	var flg_chkd = $(this).find(':checkbox').is(':checked');
	
	if(flg_chkd == true){
		$(this).removeClass("checked");
		$(this).find(':checkbox').attr('checked', false);
		$(this).css("color","gray");
	}
	else{
		$(this).addClass("checked");
		$(this).find(':checkbox').attr('checked', true);
				$(this).css("color","black");
	}
});



/* ============================== 郵便番号・住所検索 検索結果テーブル  ============================== */
$(function(){
  $('#gesecond-resulttable tr').click(function(){
    //alert('test');
    var checked = 'gesecond-pseudo-checked';
    $(this).addClass(checked).find(':radio').attr('checked', 'checked');
    $(this).siblings().removeClass(checked).find(':radio').attr('checked', false);
  });
});



/* ============================== 開閉パネル　gesecond-toggle-panel  ============================== */

$(function(){
  $(".gesecond-hide-contents").hide();
  $('.gesecond-toggle-operation-button').click(function(){
    $(this).toggleClass("gesecond-toggle-open");
	if($(this).parents(".gesecond-toggle-panel").find(".gesecond-hide-contents").css('display') == 'none') {
		$(this).parents(".gesecond-toggle-panel").find(".gesecond-hide-contents").slideDown();
	}
	else {
		$(this).parents(".gesecond-toggle-panel").find(".gesecond-hide-contents").slideUp();
	}
	
	if( "詳しく見る" == $(this).children("span").text()) {
		$(this).children("span").text("閉じる");
	} else {$(this).children("span").text("詳しく見る")}
	
	
  });
});

/* ============================== プリロードイメージ ============================== */
	$('<img>').attr('src', 'images/submit_next_o.png');
	$('<img>').attr('src', 'images/submit_back_o.png');
	$('<img>').attr('src', 'images/account_info_open_bg.png');
	$('<img>').attr('src', 'images/globa_menu_open_bg.png');
	$('<img>').attr('src', 'images/top_main_menu_01_o.png');
	$('<img>').attr('src', 'images/top_main_menu_02_o.png');
	$('<img>').attr('src', 'images/top_main_menu_03_o.png');
	$('<img>').attr('src', 'images/top_main_menu_04_o.png');	
	$('<img>').attr('src', 'images/addinfo_check_entry_on.png');
	$('<img>').attr('src', 'images/addinfo_check_entry_on_o.png');
	$('<img>').attr('src', 'images/addinfo_check_contract_off_o.png');
	$('<img>').attr('src', 'images/addinfo_check_contract_on.png');
	$('<img>').attr('src', 'images/addinfo_check_contract_on_o.png');
	$('<img>').attr('src', 'images/addinfo_check_watch_off.png');
	$('<img>').attr('src', 'images/addinfo_check_watch_off_o.png');
	$('<img>').attr('src', 'images/addinfo_check_watch_on.png');
	$('<img>').attr('src', 'images/addinfo_check_watch_on_o.png');
	$('<img>').attr('src', 'images/addinfo_check_money_off.png');
	$('<img>').attr('src', 'images/addinfo_check_money_off_o.png');
	$('<img>').attr('src', 'images/addinfo_check_money_on.png');
	$('<img>').attr('src', 'images/addinfo_check_money_on_o.png');


/* ============================== デバイス判定 ============================== */
	//ipadの場合　class iPadを追加
	$(window).load(function () {
   		if (navigator.userAgent.indexOf('iPad') != -1){
			$('html').addClass('iPad');
			/*<meta name="format-detection" content="telephone=no" />*/
			
			}
	});
/* ============================== placeholder ============================== */
$(function() {
  $('[placeholder]').ahPlaceholder({
    placeholderColor : '#b2b2b2',
    placeholderAttr : 'placeholder',
    likeApple : false
  });
});




});
