//Classification: GE Confidential
/**
*
* File Name: A031.js (ＷＥＢ申込(申込情報変更)js)
*　　　　 
* Created: 2012/9/8
* Original Author: CuiShunlin(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:58:52 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.3 $
* $Author: CuiShunlin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/9/8		CuiShunlin		新規作成
*	2.0		2013/2/22		SunJiaYang		サーバのチェックメッセジー内容表示位置調整
*	3.0		2013/3/06		SunJiaYang		追加できる物件は５物件までに制限を追加
*	4.0		2013/3/13		SunJiaYang		追加した物件の設置先住所は「お客様住所」でプリセット
*	5.0		2014/05/28		SunJiaYang		GEA3_SECOND No.27:申込コメント・納品予定日を追加します
**/
var bukkenFunction = {
	//最大物件数	
	maxBukenCount:5,
	
	init:function(){
		//物件が１件しかない場合、削除ボタンを削除する
		if ($('div.bukenDiv').length == 1) {
			$('div.bukenDiv').find('a#gesecond-hide-panel-button-01').hide();
		}
		if ($('div.bukenDiv').length > bukkenFunction.maxBukenCount) {
			$('div.bukenDiv').find('a#gesecond-hide-panel-button-01').hide();
		}
		
		if ($('div.bukenDiv').length >= bukkenFunction.maxBukenCount) {
			$('a#addBukenDiv').hide();
		}
		
		$('div.bukenDiv').each(function(index,element){
			//一つ物件DIVを初期化する
			bukkenFunction.initBukenDiv($(this));
			//一つ物件DIVのイベントを追加する
			bukkenFunction.addEvent($(this));
		});
	},
	addEvent:function(bukenDiv){
	
		//商品区分clickイベントを追加
		bukenDiv.find('#hinKbnSelect').change(function(){
			bukkenFunction.changeHinCdList($(this));
			var item = bukenDiv.find('#hinCdSelect').text();
			if (item.indexOf('なし') != -1) {
				bukenDiv.find('#hinCdSelect').find("option").filter("option[name='blank']").remove();
				bukenDiv.find('#hinCdSelect').find("option").filter("option[name='01'][value='']").attr('selected',true);
			}else{
				bukenDiv.find('#hinCdSelect').find("option").filter("option[name='blank']").attr('selected',true);
			}
			getDivByBukenId($(this).data('bukenId')).find('#hiddenhHinKbn').val($(this).val());
			//商品区分名称を設定する
			getDivByBukenId($(this).data('bukenId')).find('#hiddenhHinKbnNm').val($(this).find("option:selected").text());
			//過去6か月の契約物件から選択（仮）以外の場合
			if(bukenDiv.find('#hinKbnSelect').val() != '01') {
				//自由入力欄を非表示
				bukenDiv.find('.gesecond-free-input-area').hide();
			}
		});
		
		//商品名clickイベントを追加
		bukenDiv.find('#hinCdSelect').change(function(){
			var bukenDiv = getDivByBukenId($(this).data('bukenId'));
			
			if(bukenDiv.find('#hinKbnSelect').val() == '01' && $(this).val() == 'ZZZ999') {
				//自由入力欄を表示
				bukenDiv.find('.gesecond-free-input-area').show('normal');
				bukenDiv.find('.gesecond-free-input-area').find('#freeInputText').val('');
			} else {
				bukenDiv.find('.gesecond-free-input-area').hide();
			}
		
			bukenDiv.find('#hiddenHinCd').val($(this).val());
			//商品名名称を設定する
			bukenDiv.find('#hiddenHinNm').val($(this).find("option:selected").text());
		});
		
		//自由入力の入力内容を全角に転換
		bukenDiv.find('#freeInputText').blur(function(){
			$(this).val(ByteToDoubleByte($(this).val()));
		});
		//数量入力欄
		bukenDiv.find('#hinNumText').blur(function(){
			$(this).val(DoubleByteToByte($(this).val()));
		});
		
		//型式転換
		bukenDiv.find('#kataText').blur(function(){
			$(this).val(DoubleByteToByte($(this).val()));
			onblurSmallKana($(this).get(0));
		});
		
		//以下住所入力欄
		bukenDiv.find('#sechiJuShoDetailText').blur(function(){
			$(this).val(ByteToDoubleByte($(this).val()));
		});
		
		//郵便番号
		bukenDiv.find('#sechizipNo1Text,#sechizipNo2Text').blur(function(){
			$(this).val(DoubleByteToByte($(this).val()));
		});
		
		bukenDiv.find('#sechizipNo1Text,#sechizipNo2Text').change(function(){
			var bukenDiv = getDivByBukenId($(this).data('bukenId'));
			bukenDiv.find('#hiddenSechishikucd').val("");
			bukenDiv.find('#hiddenSechizipNo').val("");
			bukenDiv.find('#hiddenSechiJuShoKanji').val("");
			bukenDiv.find('#spanSechiJuShoKanji').text("");
			bukenDiv.find('#sechiJuShoDetailText').val("");
			bukenDiv.find('#sechiJuShoDetailHid').val("");
		});
		
		//設置場所clickイベントを追加
		bukenDiv.find('.gesecond-radio').click(function(){
			var bukenDiv = getDivByBukenId($(this).data('bukenId'));
			var checkedRadio = bukenDiv.find('.gesecond-radio:checked');
			//エラーメッセージをクリアする
			bukenDiv.find('#hiddenSechiKbnNm').parent().nextAll('p.gesecond-error').remove();
			//そのたを選択する場合
			if (checkedRadio.val() == '3') {
				//住所入力場所を表示する
				bukenDiv.find(('ul#otherAddress')).slideDown();
			} else {
				//お客様住所と同じ場合、住所入力場所を隠す
				bukenDiv.find(('ul#otherAddress')).slideUp();
				//入力された住所データをクリアする
				bukenDiv.find('#hiddenSechishikucd').val("");
				bukenDiv.find('#sechizipNo1Text').val("");
				bukenDiv.find('#sechizipNo2Text').val("");
				bukenDiv.find('#hiddenSechizipNo').val("");
				bukenDiv.find('#hiddenSechiJuShoKanji').val("");
				bukenDiv.find('#spanSechiJuShoKanji').text("");
				bukenDiv.find('#sechiJuShoDetailText').val("");
				bukenDiv.find('#sechiJuShoDetailHid').val("");
				//エラー情報をクリアする
				bukenDiv.find('#otherAddress').find("p.gesecond-error").remove();
				bukenDiv.find('#otherAddress').find(".gesecond-error").removeClass("gesecond-error");
			}
			bukenDiv.find('.gesecond-radio').parent().removeClass('gesecond-checked')
			checkedRadio.parent().addClass('gesecond-checked');
			bukenDiv.find('#hiddenSechiKbn').val(checkedRadio.val());
			bukenDiv.find('#hiddenSechiKbnNm').val(checkedRadio.nextUntil('span.gesecond-inner').text());
		});
		
		//住所検索
		bukenDiv.find("#searchAddressButton").click(function () {
		
			//google analytics トラッキング 20140424
			sendEvents( "geEventCommon" ,"「住所検索」ボタンを押下");
			//google analytics トラッキング 20140424
		
			var bukenDiv = getDivByBukenId($(this).data('bukenId'));
			
			var MathbukenDiv = $('div.bukenDiv');
			var j = 0;
			for(i=0;i< $('div.bukenDiv').length;i++){
				var BeforSub = MathbukenDiv[i].getAttribute("id").substring(21,22);
				var AfterSub = $(this).data('bukenId').substring(21,22);
				if(BeforSub < AfterSub){
					j = j+1;
				}
			}
			var NewBukenId = "mousikomi.bukkenList["+j+"]";
			//商品名selectBox
			var hinCdSelectBox = bukenDiv.find('#hinCdSelect');
			//商品名名称を設定する
			if(hinCdSelectBox.find("option:selected").text() == ""){
				bukenDiv.find('#hiddenHinCd').val("");
			}
			//郵便番号検索
			var sechizipNo1Text = bukenDiv.find('#sechizipNo1Text');
			var sechizipNo2Text = bukenDiv.find('#sechizipNo2Text');
			
			// 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 start
			//エラー表示を削除
			sechizipNo1Text.parent().parent().find("p.gesecond-error").remove();
			sechizipNo1Text.parent().parent().find("input").removeClass("gesecond-error");
			
			//郵便番号の後4桁半角数字判定 & 4桁以外判定
			if (sechizipNo2Text.val() != '' && (!sechizipNo2Text.val().match(/^[0-9]+$/) || sechizipNo2Text.val().length != 4)) {
				addErrorToEle(sechizipNo2Text, sechizipNo2Text.parent(), "郵便番号後４桁に半角数字で入力してください。");
			}
			
			//郵便番号の前3桁半角数字判定 & 3桁以外判定
			if ((sechizipNo1Text.val() == "" && sechizipNo2Text.val() != "") || (sechizipNo1Text.val() != "" && (!sechizipNo1Text.val().match(/^[0-9]+$/) || (sechizipNo1Text.val().length != 3)))) {
				addErrorToEle(sechizipNo1Text, sechizipNo2Text.parent(), "郵便番号前３桁に半角数字で入力してください。");
			}
			
			//エラーの際の処理
			if(sechizipNo1Text.parent().parent().find("p.gesecond-error").size() > 0){
				$('html,body').animate({ scrollTop: sechizipNo1Text.parent().find("p.gesecond-error:first").offset().top-40 }, 'slow');
				return false;
			}
			// 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 end
			
			$(this).addClass('clicked');
			document.forms['A031Form'].elements['bukenDiv'].value = NewBukenId;
			var ua = navigator.userAgent.toLowerCase();
			//IE、FIREFOX、CHROMEの場合
			if (ua.match(/firefox/i) == "firefox" || ua.match(/msie/i) == "msie" || ua.match(/chrome/i) == "chrome") {
				if (sechizipNo1Text.val() == "" && sechizipNo2Text.val() == "") {
					//住所検索子画面を呼び出す
					var url = "A027_02.do?mode=SELINI&ankZip1=" + sechizipNo1Text.val() + "&ankZip2=" + sechizipNo2Text.val();
					popUpWindow(url,1200,800,0,0,0,1,0,0);
				} else {
					$("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
					$('#loading-wrapper').height($("body").height());
					$('#loading-wrapper').width($("body").width());
					setTimeout(function(){
						document.forms["A031Form"].elements["mode"].value = 'SELADDR';
						document.forms["A031Form"].elements["postCd1"].value = sechizipNo1Text.val();
						document.forms["A031Form"].elements["postCd2"].value = sechizipNo2Text.val();
						document.forms["A031Form"].submit();
					}, 1000);
					$(window).unload(function(){
						$("#loading").remove();
					});
				}
			}
			//iPadの場合
			else if (ua.match(/ipad/i) == "ipad") {
				var src;
				var zipno1 = sechizipNo1Text.val();
				var zipno2 = sechizipNo2Text.val();
				if (zipno1 == "" && zipno2 == "") {
					src = "A027_02.do?mode=SELINI";
				} else if (zipno1 != "") {
					src = "A027_02.do?mode=SELINI&ankZip1=" + zipno1 + "&ankZip2=" + zipno2;
				}
				window.frames["jushoAreaFrame"].location = src + "&random=" +Math.random();
				window.frames["jushoAreaFrame"].document.forms["A027_02Form"].elements["a027vo01.zipNo1"].value = zipno1;
				window.frames["jushoAreaFrame"].document.forms["A027_02Form"].elements["a027vo01.zipNo2"].value = zipno2;
				window.frames["jushoAreaFrame"].document.getElementById("selectPrefectural").value = "";
				window.frames["jushoAreaFrame"].document.getElementById("selectMunicipality").value = "";
				window.frames["jushoAreaFrame"].document.getElementById("buildingName").value = "";
			}
			//SAFARIの場合
			else {
				//住所検索子画面を呼び出す
				var url = "A027_02.do?mode=SELINI&ankZip1=" + sechizipNo1Text.val() + "&ankZip2=" + sechizipNo2Text.val();
				popUpWindow(url,1200,800,0,0,0,1,0,0);
			}
		});
		
		//この物件情報を消去onclick
		bukenDiv.find('a#gesecond-hide-panel-button-01').click(function(){
		
			//google analytics トラッキング 20140424
			sendEvents( "geEventCommon" ,"「この物件情報を消去」ボタンを押下");
			//google analytics トラッキング 20140424
		
			var bukenDiv = getDivByBukenId($(this).data('bukenId'));
			bukkenFunction.deleteBukenDiv(bukenDiv);
		});
		
	},
	initBukenDiv:function(bukenDiv){
		var bukenId = bukenDiv.attr('id');
		//商品名selectBox
		var hinCdSelectBox = bukenDiv.find('#hinCdSelect');
		//商品区分selectBox
		var hinKbnSelectBox = bukenDiv.find('#hinKbnSelect');
		//商品区分
		var hiddenhHinKbn = bukenDiv.find('#hiddenhHinKbn').val();
		//商品名
		var hiddenHinCd = bukenDiv.find('#hiddenHinCd').val();
		
		//該当ULの商品名オプションリストを保存する
		hinCdSelectBox.data('hinCdOptions', hinCdSelectBox.find('option'));
		
		//divのId「mousikomi.bukkenList[0-998]」をプロジェクトに保存する
		//商品区分selectBox
		hinKbnSelectBox.data('bukenId', bukenId);
		//商品名selectBox
		hinCdSelectBox.data('bukenId', bukenId);
		//設置場所radioButton
		bukenDiv.find('.gesecond-radio').data('bukenId', bukenId);
		//物件消去Link
		bukenDiv.find('a#gesecond-hide-panel-button-01').data('bukenId', bukenId);
		//住所検索Button
		bukenDiv.find("#searchAddressButton").data('bukenId', bukenId);
		
		bukenDiv.find('#sechizipNo1Text,#sechizipNo2Text').data('bukenId', bukenId);
		
		//商品区分を選択する
		hinKbnSelectBox.find("option").filter("option[value='"+ hiddenhHinKbn +"']").attr('selected',true);
		
		//商品区分名称を設定する
		bukenDiv.find('#hiddenhHinKbnNm').val(hinKbnSelectBox.find("option:selected").text());
		
		//商品名を選択する
		bukkenFunction.changeHinCdList(hinKbnSelectBox, hiddenHinCd);
		
		//商品名名称を設定する
		bukenDiv.find('#hiddenHinNm').val(hinCdSelectBox.find("option:selected").text());
		
		//過去6か月の契約物件から選択・その他の場合、空白項目を削除する。
		var item = bukenDiv.find('#hinCdSelect').text();
		if(bukenDiv.find('#hinKbnSelect').val() == '01' && item.indexOf('なし') != -1) {
			bukenDiv.find('#hinCdSelect').find("option").filter("option[name='blank']").remove();
			bukenDiv.find('#hinCdSelect').find("option").filter("option[name='01'][value='']").attr('selected',true);
		}else if(bukenDiv.find('#hinKbnSelect').val() == '08'){
			bukenDiv.find('#hinCdSelect').find("option").filter("option[value='"+hiddenHinCd+"']").attr('selected',true);
		}
		//自由入力欄の表示を設定する
		if(bukenDiv.find('#hinKbnSelect').val() == '01' && bukenDiv.find('#hinCdSelect').val() == 'ZZZ999') {
			bukenDiv.find('.gesecond-free-input-area').show();
		} else {
			bukenDiv.find('.gesecond-free-input-area').hide();
		}
		
		var hiddenSechiKbn = bukenDiv.find('#hiddenSechiKbn').val();
		//設置場所が未設定される場合、「」をdefaltにする
		if (hiddenSechiKbn != '') {
			
			//設置場所を選択する
			bukenDiv.find('.gesecond-radio[value="'+ hiddenSechiKbn +'"]').attr('checked',true);
			
			if (hiddenSechiKbn == '3') {
				bukenDiv.find(('ul#otherAddress')).show();
			}
			
			bukenDiv.find('.gesecond-radio[value="'+ hiddenSechiKbn +'"]').parent().addClass('gesecond-checked');
			bukenDiv.find('#hiddenSechiKbnNm').val(bukenDiv.find('.gesecond-radio[value="'+ hiddenSechiKbn +'"]').nextUntil('span.gesecond-inner').text());
		}

		//物件単価
		var price = bukenDiv.find('#hiddenPrice');

		//商品名コードを保存する
		price.data('hinCd', hinCdSelectBox.val());
		
		var makerNm = bukenDiv.find('#makerNmText').val();
		var kata = bukenDiv.find('#kataText').val();
		//メーカ名は未入力の場合判断しない
		if (makerNm!='') {
			price.data('makerNm', makerNm);
		}
		//型式は未入力の場合判断しない
		if (kata != '') {
			price.data('kata', kata);
		}
		
		
		//bukenDiv.find('input[name="makerNm"]').attr('placeholder', 'HP');TODO
	},
	resetPrice:function(){
		$('div.bukenDiv').each(function(index,element){
			
			//「物件単価」のクリア
			var price = $(this).find('#hiddenPrice');
			//物件名の変更場合、クリアする
			if (price.data('hinCd') != $(this).find('#hinCdSelect').val()) {
				price.val("");
			}
			//メーカ名は変更の場合、クリアする
			if (price.data('makerNm') && price.data('makerNm') != $(this).find('#makerNmText').val()) {
				price.val("");
			}
			//型式は変更の場合、クリアする
			if (price.data('kata') && price.data('kata') != $(this).find('#kataText').val()) {
				price.val("");
			}
			//郵便番号の編集
			var sechizipNo1Text = $(this).find('#sechizipNo1Text');
			var sechizipNo2Text = $(this).find('#sechizipNo2Text');
			var hiddenSechizipNo = $(this).find('#hiddenSechizipNo');
			hiddenSechizipNo.val(sechizipNo1Text.val() + sechizipNo2Text.val());
			
		});
	},
	//商品区分により、商品名オプションのリストを変更する
	changeHinCdList:function(hinKbnSelectBox, hinCd){
		var hinKbn = hinKbnSelectBox.val();
		var bukenIdNew = hinKbnSelectBox.data('bukenId');
		var hinCdSelectBox = getDivByBukenId(bukenIdNew).find('#hinCdSelect');
		
		//商品名のオプションをクリア
		hinCdSelectBox.empty();
		//空きのオプションを追加
		hinCdSelectBox.append(hinCdSelectBox.data('hinCdOptions').filter("option[name='blank']"));
		//該当商品区分のオプションを追加
		hinCdSelectBox.append(hinCdSelectBox.data('hinCdOptions').filter("option[name='"+hinKbn+"']"));
		
		if ($.browser.msie) {
			hinCdSelectBox.hide().show();
		}
		if (hinCd && hinCd != ""){
			hinCdSelectBox.find("option").filter("option[value='"+ hinCd +"']").attr('selected',true);
		} else {
			if (hinKbn == '01') {
				//過去6か月の契約物件から選択・その他
				//hinCdSelectBox.find("option").filter("option[name='blank']").remove();
				hinCdSelectBox.find("option").filter("option[name='blank'][value='']").attr('selected',true);
			} else {
				//過去6か月以外の商品区分
				hinCdSelectBox.find("option").filter("option[name='blank']").attr('selected',true);
			}
		}
	},
	//この物件情報を消去
	deleteBukenDiv:function(bukenDiv){
		bukenDiv.slideUp('fast', function(){
			$(this).remove();
			//物件が１件しかない場合、削除ボタンを削除する
			if ($('div.bukenDiv').length == 1) {
				$('div.bukenDiv').find('a#gesecond-hide-panel-button-01').hide();
			}
			//最大件数以下の場合物件追加ボタンを表示する。
			if ($('div.bukenDiv').length < bukkenFunction.maxBukenCount) {
				$('a#addBukenDiv').show();
			}
		});
	},
	//物件を追加
	addBukenDiv:function(){
		var lastBukenDiv = $('div.bukenDiv:last');
		
		var lastBukenIndex = lastBukenDiv.attr('name');
		
		var newBukenIndex = parseInt(lastBukenIndex) + 1;
		
		var newBukenId = 'mousikomi.bukkenList['+ newBukenIndex +']';
		
		//新物件をコピーする
		var newBukenDiv = $('#newBukenDiv').clone(false);
		
		if($.browser.msie) {
			//browserはIEの場合、header文字のstyleをセットする
			newBukenDiv.find('.gesecond-heading-lvl02 h2').addClass('h2OfHeaderForIE');
		}
		//追加
		lastBukenDiv.after(newBukenDiv);
		
		//編集
		newBukenDiv.addClass('bukenDiv');
		
		//divを再命名する
		newBukenDiv.attr('id', newBukenId).attr('name', newBukenIndex);
		
		//inputを再命名する
		newBukenDiv.find('input[name*=newBukenDiv]').each(function(){
			var orignalName = $(this).attr('name');
			orignalName = orignalName.replace('newBukenDiv', newBukenId);
			$(this).attr('name', orignalName);
		});
		
		//radioを再命名する
		newBukenDiv.find('label[for="radioSameAdress"]').attr('for', 'radioSameAdress' + newBukenIndex);
		newBukenDiv.find('input[id="radioSameAdress"]').attr('id', 'radioSameAdress' + newBukenIndex).attr('name','RadioSechiKbn' + newBukenIndex);
		newBukenDiv.find('label[for="radioOtherAdress"]').attr('for', 'radioOtherAdress' + newBukenIndex);
		newBukenDiv.find('input[id="radioOtherAdress"]').attr('id', 'radioOtherAdress' + newBukenIndex).attr('name','RadioSechiKbn' + newBukenIndex);
		//divを初期化
		bukkenFunction.initBukenDiv(newBukenDiv);
		
		//商品区分が「過去6か月の契約物件から選択」を表示
		newBukenDiv.find('#hiddenhHinKbn').val("01");
		newBukenDiv.find('#hiddenhHinKbnNm').val("過去6か月の契約物件から選択");
		newBukenDiv.find('#hinKbnSelect').find("option").filter("option[value='01']").attr('selected',true);
		
		//各々イベントを追加する
		bukkenFunction.addEvent(newBukenDiv);
		
		var hiddenSechiKbn = newBukenDiv.find('#hiddenSechiKbn').val();
		//設置場所が未設定される場合、「」をdefaltにする
		if (hiddenSechiKbn == '') {
			bukenDiv.find('.gesecond-radio[value="1"]').attr('checked',true);
			bukenDiv.find('.gesecond-radio[value="1"]').parent().addClass('gesecond-checked');
			bukenDiv.find('#hiddenSechiKbnNm').val(bukenDiv.find('.gesecond-radio[value="1"]').nextUntil('span.gesecond-inner').text());
		}
		//商品区分が「過去6か月の契約物件から選択・その他」イベントを追加
		bukkenFunction.changeHinCdList(newBukenDiv.find('#hinKbnSelect'));
		var item = newBukenDiv.find('#hinCdSelect').text();
		if (item.indexOf('なし') != -1){
			newBukenDiv.find('#hinCdSelect').find("option").filter("option[name='blank']").remove();
			newBukenDiv.find('#hinCdSelect').find("option").filter("option[name='01'][value='']").attr('selected',true);
		}else{
			newBukenDiv.find('#hinCdSelect').find("option").filter("option[name='blank']").attr('selected',true);
		}
		//表示
		newBukenDiv.show('normal');
		
		//物件が１件しかない場合、削除ボタンを表示する
		if ($('div.bukenDiv').length > 1) {
			$('div.bukenDiv').find('a#gesecond-hide-panel-button-01').show();
		}
		//最大件数を超える場合物件追加ボタンを削除する。
		if ($('div.bukenDiv').length >= bukkenFunction.maxBukenCount) {
			$('a#addBukenDiv').hide();
		}
		//20151209 Mod by shanyi for 郵便番号入力の修正 start
		//郵便番号keyup
		/*$("input[name$=sechizipNo1]").bind('keyup', 
		function () {
			var str;
			str = $(this).val();
			if (str.length == 3) {
				$(this).next().next().focus();
				$(this).next().next().select();
			}
	});*/
		//20151209 Mod by shanyi for 郵便番号入力の修正 end
	},
	validation:function(){
		$('div.bukenDiv').each(function(index,element){
			//商品区分セレクトボックスのチェック
			var hinKbnSelect = $(this).find("#hinKbnSelect");
			if(hinKbnSelect.val() == ""){
				addErrorToEle(hinKbnSelect, hinKbnSelect, '商品区分を選択してください。');
			}
			
			//商品名セレクトボックスのチェック
			var hinCdSelect = $(this).find("#hinCdSelect");
			if(hinCdSelect.val() == ""){
				addErrorToEle(hinCdSelect, hinCdSelect, '商品名を選択してください。');
			}
			
			//自由入力
			var freeInputText = $(this).find("#freeInputText");
			if(hinKbnSelect.val() == '01' && hinCdSelect.val() == 'ZZZ999') {
				//自由入力が全角文字15以外を入力する場合エラー
				if (freeInputText.val() == '') {
					addErrorToEle(freeInputText, freeInputText, '全角で入力してください。');
				} else if (!ChkZenkakuAll(freeInputText.val()) || freeInputText.val().length > 15) {
					addErrorToEle(freeInputText, freeInputText, '全角15文字以内で入力ください。');
				}
			}
			
			//メーカー
			var makerNmText = $(this).find("#makerNmText");
			//メーカー名が全角文字12以外を入力する場合エラー
			if (makerNmText.val() != '' && !ChkZenkakuAll(makerNmText.val()) || makerNmText.val().length > 12) {
				addErrorToEle(makerNmText, makerNmText, '全角12文字以内で入力ください。');
			//メーカー名は利用出来ない外字が含まれています
			} else if (makerNmText.val() != '' && isPaticular2(makerNmText.val())) {
				addErrorToEle(makerNmText, makerNmText, 'メーカー名には利用出来ない外字が含まれています。');
			}
			
			//型式のチェック
			var kataText = $(this).find("#kataText");
			//型式が半角15文字以内を入力する場合エラー
			if (!kataText.val().match(/^[ !#$&()*+,-./0123456789:;=?@ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz|｡｢｣､･ｦｧｨｩｪｫｬｭｮｯｰｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜﾝﾞﾟ]*$/)){
				kataText.addClass("gesecond-error").parent().append('<p class="gesecond-error">半角文字で入力してください。</p>');
			} else if (kataText.val().length > 15) {
				kataText.addClass("gesecond-error").parent().append('<p class="gesecond-error">半角15文字以内で入力ください。</p>');
			}
			
			//製造番号のチェック
			var manufacturingNoText = $(this).find("#manufacturingNoText");
			//製造番号が半角文字じゃない場合エラー
			if (manufacturingNoText.val() != '' && !isPaticular1(manufacturingNoText.val())) {
				addErrorToEle(manufacturingNoText, manufacturingNoText, '製造番号には利用出来ない記号が含まれています。');
			} else if (manufacturingNoText.val().length > 15){
				addErrorToEle(manufacturingNoText, manufacturingNoText, '15桁以内で入力ください。');
			}
			
			//数量
			var hinNumText = $(this).find("#hinNumText");
			//必須入力
			if(hinNumText.val() == ""){
				addErrorToEle(hinNumText, hinNumText, '数量は必須入力項目です。');
			//半角数字
			} else if (!hinNumText.val().match(/^[0-9]+$/)){
				addErrorToEle(hinNumText, hinNumText, '半角数字で入力ください。');
			//3桁以内
			} else if (hinNumText.val().length > 3) {
				addErrorToEle(hinNumText, hinNumText, '3桁以内半角数字で入力ください。');
			// 20160223 add by shanyi for チェック追加 物件数量>0 start
			} else if (hinNumText.val() == "0") {
				addErrorToEle(hinNumText, hinNumText, '数量は0以上で入力してください。');
			}
			// 20160223 add by shanyi for チェック追加 物件数量>0 end
			
			//設置先区分
			var radioChecked = $(this).find('.gesecond-radio:checked');
			if (radioChecked.length == 0) {
				addErrorToEle(null, $(this).find('#hiddenSechiKbnNm').parent(), "　設置場所をご選択ください。");
				
			} else if(radioChecked.val() == '3') {
			
				//設置先市区コード
				//var hiddenSechishikucd = $(this).find('#hiddenSechishikucd');
				//if(hiddenSechishikucd.val() == '') {
					//addErrorToEle(null, $(this).find('#searchAddressButton').parent().parent().parent(), "住所検索を行ってください。");
				//}
				
				//郵便番号のチェック
				var sechizipNo1Text = $(this).find('#sechizipNo1Text');
				var sechizipNo2Text = $(this).find('#sechizipNo2Text');
			
				// 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 start
				//郵便番号の後4桁必須入力
				if (sechizipNo2Text.val() == "") {
					addErrorToEle(sechizipNo2Text, sechizipNo2Text.parent(), "郵便番号の後４桁は必須入力項目です。不明な場合は住所検索を行ってください。");
				//郵便番号の後4桁半角数字判定 & 4桁以外判定
				} else if (!sechizipNo2Text.val().match(/^[0-9]+$/) || sechizipNo2Text.val().length != 4) {
					addErrorToEle(sechizipNo2Text, sechizipNo2Text.parent(), "郵便番号後４桁に半角数字で入力してください。不明な場合は住所検索を行ってください。");
				}			
				//郵便番号の前3桁必須入力
				if (sechizipNo1Text.val() == "") {
					addErrorToEle(sechizipNo1Text, sechizipNo2Text.parent(), "郵便番号の前３桁は必須入力項目です。不明な場合は住所検索を行ってください。");
				//郵便番号の前3桁半角数字判定 & 3桁以外判定
				}else if (!sechizipNo1Text.val().match(/^[0-9]+$/) || sechizipNo1Text.val().length != 3) {
					addErrorToEle(sechizipNo1Text, sechizipNo2Text.parent(), "郵便番号前３桁に半角数字で入力してください。不明な場合は住所検索を行ってください。");
				}	
				// 20151124 Mod by ShanYi for 住所検索のボタンの位置を移動 end
				
//				20151028 add by ShanYi for 都道府県市区の必須チェック start
				var hiddenSechiJuShoKanji = $(this).find('#hiddenSechiJuShoKanji');
				if(hiddenSechiJuShoKanji.val() == ""){
					addErrorToEle(hiddenSechiJuShoKanji, hiddenSechiJuShoKanji, "空にすることはできません。");
					hiddenSechiJuShoKanji.after("<br>");
				}
//				20151028 add by ShanYi for 都道府県市区の必須チェック end
				//以下住所
				var sechiJuShoDetailText = $(this).find('#sechiJuShoDetailText');
				var sechiJuShoDetailHid = $(this).find('#sechiJuShoDetailHid');
				if (sechiJuShoDetailText.val() == "") {
					addErrorToEle(sechiJuShoDetailText, sechiJuShoDetailText, "以下住所を入力して下さい。");
				//住所は全角30文字チェック
				} else if (!ChkZenkakuAll(sechiJuShoDetailText.val()) || sechiJuShoDetailText.val().length > 30) {
					addErrorToEle(sechiJuShoDetailText, sechiJuShoDetailText, "全角30文字以内で入力ください。");
				} else if (sechiJuShoDetailText.val() == sechiJuShoDetailHid.val()) {
					addErrorToEle(sechiJuShoDetailText, sechiJuShoDetailText, "住所の番地が未入力です。");
				}
			}
			
			// Add By SunJiaYang fro 納品予定日は当日以降で入力してください。 2014/11/11 Start
			// 納品予定日
			var dateOfnouhinObj = $('#dateOfnouhin');
			var imgOfnouhin = $('#imgOfnouhin');
			
			// 不要な納品予定日入力必須チェック   MOD BY ShanYi 20190908 start
			//if(dateOfnouhinObj.val() !="" && !ChkFutureDate(dateOfnouhinObj.val())){
			if(dateOfnouhinObj.val() !="" && dateOfnouhinObj.val() != "YYYY/MM/DD" && !ChkFutureDate(dateOfnouhinObj.val())){
			// 不要な納品予定日入力必須チェック   MOD BY ShanYi 20190908 end
				//2015-11-12 add by shanyi for 同じエラーメッセージが重複表示の修正  start
				$('#dateOfnouhin').removeClass("gesecond-error");
				$('#imgOfnouhin').removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
				//2015-11-12 add by shanyi for 同じエラーメッセージが重複表示の修正  end
				dateOfnouhinObj.addClass("gesecond-error").parent().append('<p class="gesecond-error">納品予定日は当日以降で入力してください。</p>');
			}
			
			$('#dateOfnouhin').focus(function () {
				$('#dateOfnouhin').removeClass("gesecond-error");
				$('#imgOfnouhin').removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
			});
			
			$('#imgOfnouhin').click(function () {
				$('#dateOfnouhin').removeClass("gesecond-error");
				$('#imgOfnouhin').removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
			});
			// Add By SunJiaYang fro 納品予定日は当日以降で入力してください。 2014/11/11 End
		
		});
	}
	
};

var leaseFunction = {
	init : function(){
		//リース期間を設定する
		if ($('select#selectLeasePeriod').length != 0) {
			$('select#selectLeasePeriod').find("option").filter("option[value='"+ $('#leaseKikan').val() +"']").attr('selected',true);
		}
		//金額欄にカンマ追加
		$('.gesecond-text-money').each(function(){
			$(this).val(DoubleByteToByte($(this).val()));
			$(this).val(numCommaSet($(this).val()));
		});
		//対象のイベントを追加する
		leaseFunction.addEvent();
	},
	addEvent: function(){
		//リース期間
		$('select#selectLeasePeriod').change(function(){
			$('#leaseKikan').val($(this).val());
		});
		//金額欄にカンマ追加
		$('.gesecond-text-money').blur(function(){
			$(this).val(DoubleByteToByte($(this).val()));
			onblurSmallKana($(this).get(0));
			$(this).val(numCommaSet($(this).val()));
		});
		//金額欄にカンマ削除
		$('.gesecond-text-money').focus(function(){
			$(this).val(numCommaDel($(this).val()));
		});
		//支払回数
		$('#collecttimesText').blur(function(){
			$(this).val(DoubleByteToByte($(this).val()));
		});
		
	},
	validation: function() {
	
		//月額リース料（税抜）/物件価格合計（税抜）
		var takText = $('#takText');
		//リース期間
		var selectLeasePeriod = $('#selectLeasePeriod');
		
		var errorFlag = false;
		
		if (document.forms["A031Form"].elements["mousikomi.styleno"].value == "701") {
			
			//リース期間が未選択
			if (selectLeasePeriod.val() =='' ) {
				selectLeasePeriod.addClass("gesecond-error").parent().append('<p class="gesecond-error">リース期間を選択してください。</p>');
				errorFlag = true;
			}
			
			//月額リース料（税抜）か物件価格合計（税抜）のいずれか一方を入力しない場合
			if (takText.val().length == 0){
				takText.addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
				errorFlag = true;
			} else {
				
				//月額リース料の半角数字チェック
				if (takText.val() != '' && !takText.val().match(/^[0-9]+$/)){
					takText.addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
					errorFlag = true;
				//10桁以内
				} else if (takText.val().length > 10) {
					takText.addClass("gesecond-error").parent().append('<p class="gesecond-error">10桁以内で入力ください。</p>');
					errorFlag = true;
				}
				
				if (document.forms["A031Form"].elements["mousikomi.priceRadio"][0].checked) {
					//月額リース料
					if (!errorFlag) {
						//リース料総額 = 月額リース料 * リース期間
						var leaseAll = parseInt(takText.val()) * parseInt(selectLeasePeriod.val());
						if (leaseAll > 10000000000) {
							takText.addClass("gesecond-error").parent().append('<p class="gesecond-error">リース料総額が上限値を超えています。月額リース料を修正ください。</p>');
							errorFlag = true;
						}
					} 
					if (!errorFlag) {
						if (takText.val() > 150000 || takText.val() < 2000) {
							var strKetTakMessage = "月額リース料は　" + numCommaSet(takText.val()) + "円でよろしいですか？";
							if (!confirm(strKetTakMessage)){
								$("#takText").focus();
								return false;
							}
						}
					}
				} else {
					//物件価格合計
					if (takText.val() < 100000 || takText.val() > 10000000) {
						var strKetTakMessage = "物件価格は　" + numCommaSet(takText.val()) + "円でよろしいですか？";
						if (!confirm(strKetTakMessage)){
							$("#takText").focus();
							return false;
						}
					}
				}
			}
		} else {
			//ビジネスローンをチェックする
			if ($('#collecttimesText').length != 0) {
				//支払回数
				var collecttimesText = $('#collecttimesText');
				//支払回数が未入力の場合
				if (collecttimesText.val() == '' || collecttimesText.val() == '0') {
					collecttimesText.addClass("gesecond-error").parent().append('<p class="gesecond-error">支払回数は必須入力項目です。</p>');
				////支払回数の半角数字チェック
				} else if (!collecttimesText.val().match(/^[0-9]+$/)){
					collecttimesText.addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
				//3桁以内
				} else if (collecttimesText.val().length > 3) {
					collecttimesText.addClass("gesecond-error").parent().append('<p class="gesecond-error">3桁以内で入力ください。</p>');
				//108以上で入力された場合
				}else if(parseInt(collecttimesText.val()) > 108){
					collecttimesText.addClass("gesecond-error").parent().append('<p class="gesecond-error">108回以下で入力してください。</p>');
					errorFlag = true;
				}
				
				//物件価格合計（税込）
				var deductBalanceText = $('#deductBalanceText');
				//物件価格合計（税込）が未入力の場合
				if (deductBalanceText.val() == '' || deductBalanceText.val() == '0') {
					deductBalanceText.addClass("gesecond-error").parent().append('<p class="gesecond-error">物件価格合計（税込）は必須入力項目です。</p>');
				//物件価格合計（税込）の半角数字チェック
				}else if (!deductBalanceText.val().match(/^[0-9]+$/)){
					deductBalanceText.addClass("gesecond-error").parent().append('<p class="gesecond-error">半角数字で入力してください。</p>');
				//10桁以内
				} else if (deductBalanceText.val().length > 10) {
					deductBalanceText.addClass("gesecond-error").parent().append('<p class="gesecond-error">10桁以内で入力ください。</p>');
				}
			}
		}
		
		// Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/06/02 Start
		//コメントテキストボックスのチェック
		var cmtOfbusText = $('#cmtOfbus');
		if (cmtOfbusText.val() != '') {
			if (cmtOfbusText.val().length > 20) {
				cmtOfbusText.addClass("gesecond-error").parent().append('<p class="gesecond-error">全角20文字以内で入力ください。</p>');
			}
		}
		// Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/06/02 End
		
		return true;
	}

};

$(function(){
	
	//物件情報を設定する
	bukkenFunction.init();
	//リース期間を設定する
	leaseFunction.init();
	
	//物件を追加onclick
	$('a#addBukenDiv').click(function(){
	
		//google analytics トラッキング 20140424
		sendEvents( "geEventCommon" ,"「物件を追加」ボタンを押下");
		//google analytics トラッキング 20140424
	
		bukkenFunction.addBukenDiv();
	});
	
	//戻るonclick
	$('#cancel').click(function(){
		if (confirm("変更を取消してよろしいでしょうか？")) {
			if ($('#hiddenFunctionType').val() == 'PDF_outPut') {
				document.forms["A031Form"].elements["mode"].value = 'REF';
			} else {
				document.forms["A031Form"].elements["mode"].value = 'BAK';
			}
			loadingWrapper();
			document.forms["A031Form"].submit();
		}
	});
	
	//変更内容を確認onclick
	$('#contentConfirm').click(function(){
		//エラー表示を削除
		$("p.gesecond-error").remove();
		$(".gesecond-error").removeClass("gesecond-error");
		
		//金額欄にカンマ削除
		$('.gesecond-text-money').each(function(){
			$(this).val(numCommaDel($(this).val()));
		});
		
		//物件情報をチェックする
		bukkenFunction.validation();
		
		//リース期間をチェックする。
		var rlt = leaseFunction.validation();
		if (!rlt) {
			return;
		}
		
		//Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 Start
		if($("#dateOfnouhin").val() == "YYYY/MM/DD"){
			$("#dateOfnouhin").val("");
		}
		//Add By SunJiaYang for GEA3_SECOND No.27:申込コメント・納品予定日を追加します 2014/05/28 End
		
		//エラーの際の処理
		if($("p.gesecond-error").size() > 0){
		
			//金額欄にカンマ追加
			$('.gesecond-text-money').each(function(){
				$(this).val(numCommaSet($(this).val()));
			});
		
			$('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
			return;
			
		} else {
			//「物件単価」のクリア
			bukkenFunction.resetPrice();
	
			document.forms["A031Form"].elements["mode"].value = 'CHK';
			document.forms["A031Form"].submit();
			
			loadingWrapper();
		}
		
	});
});
/**********************************************************************
 * 関数名	：setSearchAddr()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： 住所情報を親画面に設定する
 **********************************************************************/
function setSearchAddr(addsechizipNo1,addsechizipNo2,addrValue1, addrValue2, addrValue4, addrValue5,shikucd) {
	var bukenDiv;
	if (typeof($('#searchAddressButton.clicked').data('bukenId')) == 'undefined') {
		bukenDiv = getDivByBukenId($('#bukenDiv').val());
	} else {
		bukenDiv = getDivByBukenId($('#searchAddressButton.clicked').data('bukenId'));
	}
	
	//郵便番号
	bukenDiv.find("#sechizipNo1Text").val(String(addsechizipNo1));
	bukenDiv.find("#sechizipNo2Text").val(String(addsechizipNo2));
	
	
	//都道府県市区
	bukenDiv.find("#spanSechiJuShoKanji").text(addrValue1);
	bukenDiv.find("#hiddenSechiJuShoKanji").val(addrValue1);
	
	//以下住所
	bukenDiv.find("#sechiJuShoDetailText").val(addrValue2);
	bukenDiv.find("#sechiJuShoDetailHid").val(addrValue2);
	
	/* 設置場所市区コード*/	
	bukenDiv.find("#hiddenSechishikucd").val(shikucd);
	
	$('#searchAddressButton.clicked').removeClass('clicked');
	
	//エラー情報をクリアする
	bukenDiv.find('#otherAddress').find("p.gesecond-error").remove();
	bukenDiv.find('#otherAddress').find(".gesecond-error").removeClass("gesecond-error");
}

function setSearchAddrForOne(addsechizipNo1,addsechizipNo2,addrValue1, addrValue2, addrValue4, addrValue5, shikucd, strbukenDiv) {
	var bukenDiv = getDivByBukenId(strbukenDiv);
	//郵便番号
	bukenDiv.find("#sechizipNo1Text").val(String(addsechizipNo1));
	bukenDiv.find("#sechizipNo2Text").val(String(addsechizipNo2));
	
	//都道府県市区
	bukenDiv.find("#spanSechiJuShoKanji").text(addrValue1);
	bukenDiv.find("#hiddenSechiJuShoKanji").val(addrValue1);
	
	//以下住所
	bukenDiv.find("#sechiJuShoDetailText").val(addrValue2);
	bukenDiv.find("#sechiJuShoDetailHid").val(addrValue2);
	/* 設置場所市区コード*/	
	bukenDiv.find("#hiddenSechishikucd").val(shikucd);
	$('#searchAddressButton.clicked').removeClass('clicked');
	
	//エラー情報をクリアする
	bukenDiv.find('#otherAddress').find("p.gesecond-error").remove();
	bukenDiv.find('#otherAddress').find(".gesecond-error").removeClass("gesecond-error");
}

function popUpAddrList() {
	var bukenDiv = getDivByBukenId($("#bukenDiv"));
	var sechizipNo1Text = bukenDiv.find('#sechizipNo1Text');
	var sechizipNo2Text = bukenDiv.find('#sechizipNo2Text');
	var url = "A027_02.do?mode=SELINI&ankZip1=" + sechizipNo1Text.val() + "&ankZip2=" + sechizipNo2Text.val();
	popUpWindow(url,1200,800,0,0,0,1,0,0);
}

function popUpAddrListForOnload() {
	var url = "A027_02.do?mode=SELINI&ankZip1=" + $("#postCd1").val() + "&ankZip2=" + $("#postCd2").val();
	popUpWindow(url,1200,800,0,0,0,1,0,0);
}

function getDivByBukenId(bukenId) {
	bukenId = bukenId.replace(".","\\.").replace("[","\\[").replace("]","\\]");
	return $('div.bukenDiv[id="' + bukenId +'"]');
}

function addErrorToEle(errElement, messagePlace, message){
	var messageArea= $('<p>').addClass('gesecond-error').text(message);
	if (errElement)	{
		errElement.addClass("gesecond-error");
	}
	if (messagePlace) {
		messagePlace.after(messageArea);
	}
	
	if (errElement && messagePlace) {
		errElement.data('errMesArea', messageArea);
		//入力し直す際エラー表示をリセット
		errElement.focus(function () {
			$(this).removeClass("gesecond-error");
			
			var errMesArea = $(this).data('errMesArea');
			
			errMesArea.remove();
		
		});
	}
}

//製造番号 半角の場合return true
function isPaticular1(strValue){
    strLength = strValue.length;
    for ( j = 0; j < strLength; j++ ) {
		c = strValue.charAt(j);
		if (isByteChar(c) && strValue.match(/^[A-Z0-9@ｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜｦﾝ \\\,\.\｢\｣\(\)-\/\ﾞ\ﾟ\s]+$/)) {
			return true;
		} else {
			return false;
		}
    }
}

//メーカー名は①②③④⑤⑥⑦⑧⑨⑩⑪⑫⑬⑭⑮⑯⑰⑱⑲⑳㈲㈹㌔㎏㏍がある場合return true
function isPaticular2(strValue){
	var paticular2 = ["①","②","③","④","⑤","⑥","⑦","⑧","⑨","⑩","⑪","⑫","⑬","⑭","⑮","⑯","⑰","⑱","⑲","⑳","㈲","㈹","㌔","㎏","㏍"];
    strLength = strValue.length;
    for ( j = 0; j < paticular2.length; j++ ) {
		var changedString = strValue.replace(paticular2[j],"");
		if(changedString.length != strValue.length) {
			return true;
		}
    }
    return false;
}

/**********************************************************************
 * 関数名	：chkPostNo()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： 郵便番号の動態制御を行う
 **********************************************************************/
function chkPostNo(obj1) {
	var str;
	
	var obj2 = obj1.parentNode.childNodes[4];
	if (obj2 != "undefined") {
		str = obj1.value;
		if (((event.keyCode >= 96) && (event.keyCode <= 105)) ||
			((event.keyCode >= 48) && (event.keyCode <= 57))) {
			if (str.length == 3) {
				obj2.focus();
				obj2.select();
			}
		}
	}
}

//20151209 Mod by shanyi for 郵便番号入力の修正 start
//郵便番号keyup
/*$(document).ready(function(){
	$("input[name$=sechizipNo1]").bind('keyup', 
		function () {
			var str;
			str = $(this).val();
			if (str.length == 3) {
				$(this).next().next().focus();
				$(this).next().next().select();
			}
	});
});*/
//20151209 Mod by shanyi for 郵便番号入力の修正 end

//エラーメッセージを削除する。
function removeErrorMsg(obj){
	$(".validate").focus(function () {
		$(this).removeClass("gesecond-error").parent().find("p.gesecond-error").remove();
	});
}