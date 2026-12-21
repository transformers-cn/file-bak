//Classification: GE Confidential
/**
*
* File Name: A026.js (ＷＥＢ申込(ご担当者情報確認)js)
*　　　　 
* Created: 2008/7/9
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:58:52 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.3 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/9		TengXiaoJun		新規作成
*	2.0		2009/9/16		HuDong			電話申込（共通改修）
*	3.0		2009/9/18		WANGZHEN		電話申込（担当者情報確認）
**/

/**********************************************************************
 * 関数名	：doSubmit()
 * 引数		：flg
 * 戻り値	：なし 
 * 機能説明	： A026A.jspを呼び出す。
 **********************************************************************/
function doSubmit(flg) {
	
	//アップロードボタンを押す
	if (flg == 'NEX') {
		document.forms["A026Form"].elements["mode"].value = flg;
		document.forms["A026Form"].submit();	
	}		
}

/**********************************************************************
 * 関数名	：doAlertSubmit()
 * 引数		：flg
 * 戻り値	：なし 
 * 機能説明	： A026A.jspを呼び出す。
 **********************************************************************/
function doAlertSubmit(flg) {
	
	//アップロードボタンを押す
	if (flg == 'END') {
		if(window.confirm(getMessageByID("MSG028"))){
			// MOD BY HUDONG FOR 電話申込（共通改修） START
			//document.forms["A026Form"].action = "APPEND.do";
			// WEB申込の場合
			if (document.forms["A026Form"].elements["a026vo01.ankUkehou"].value == '6') {
				document.forms["A026Form"].action = "overMosikomi.do";
			// 電話申込の場合
			} else {
				document.forms["A026Form"].action = "overMosikomiTEL.do";
			}
			document.forms["A026Form"].submit();	
			//window.close();
			// MOD BY HUDONG FOR 電話申込（共通改修）END
		}
	}		
}

// ADD BY WANGZHEN FOR 電話申込（担当者情報確認） START
/**********************************************************************
 * 関数名	：setUkehou()
 * 引数		：
 * 戻り値	：なし 
 * 機能説明	： ラジオボタンの値をVOHidden変数に反映する。（受付方法）
 **********************************************************************/
function setUkehou() {
	var objRadio = document.forms["A026Form"].elements["ankUkehou"];
	// ラジオボタンのオプションをループして
	for (var i=0;i<objRadio.length;i++) {
		// 選択したオプションの値をHidden変数にセット
		if (objRadio[i].checked) {
			document.forms["A026Form"].elements["a026vo01.ankUkehou"].value=objRadio[i].value;
			return;
		}
	}
}
// ADD BY WANGZHEN FOR 電話申込（担当者情報確認） END
// ADD BY JiangYun FOR 電話申込（担当者情報確認） START
/**********************************************************************
 * 関数名	：chkPostNo()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： A026.jspを呼び出す。
 **********************************************************************/
function chkPostNo(obj) {
	var str;
	str = document.forms['A026Form'].elements[obj.name].value;
	if (obj.name == "a026vo01.ukeYear"){
		if (((event.keyCode >= 96) && (event.keyCode <= 105)) ||
		((event.keyCode >= 48) && (event.keyCode <= 57))) {
			if (str.length == 4) {
				document.forms['A026Form'].elements["a026vo01.ukeMonth"].focus();
				document.forms['A026Form'].elements["a026vo01.ukeMonth"].select();
			}
		}
	}
	if (obj.name == "a026vo01.ukeMonth"){
		if (((event.keyCode >= 96) && (event.keyCode <= 105)) ||
		((event.keyCode >= 48) && (event.keyCode <= 57))) {
			if (str.length == 2) {
				document.forms['A026Form'].elements["a026vo01.ukeDay"].focus();
				document.forms['A026Form'].elements["a026vo01.ukeDay"].select();
			}
		}
	}
	if (obj.name == "a026vo01.ukeDay"){
		if (((event.keyCode >= 96) && (event.keyCode <= 105)) ||
		((event.keyCode >= 48) && (event.keyCode <= 57))) {
			if (str.length == 2) {
				document.forms['A026Form'].elements["a026vo01.ukeHour"].focus();
				document.forms['A026Form'].elements["a026vo01.ukeHour"].select();
			}
		}
	}
	if (obj.name == "a026vo01.ukeHour"){
			if (((event.keyCode >= 96) && (event.keyCode <= 105)) ||
		((event.keyCode >= 48) && (event.keyCode <= 57))) {
			if (str.length == 2) {
				document.forms['A026Form'].elements["a026vo01.ukeMinute"].focus();
				document.forms['A026Form'].elements["a026vo01.ukeMinute"].select();
			}
		}
	}
}
// ADD BY JiangYun FOR 電話申込（担当者情報確認） END

// ADD BY HUDONG FOR WEB申込－取扱店担当者の追加 START
/**********************************************************************
 * 関数名	：addZeroForMonthAndDay()
 * 引数		：月(M)、日(D)
 * 戻り値	：月(MM)、日(DD)
 * 機能説明	： A026.jspを呼び出す。
 **********************************************************************/
function addZeroForMonthAndDay(value){
	if (value != null && value != ""){
		var len = value.length;
		for (var i = 0; i < len; i++) {
			value = value.replace(" ","");
		}
		if (value.toString().length == 1 && parseInt(value.toString()) >=0 && parseInt(value.toString()) <= 9){
			value = "0" + value;
		}
	}
	return value;
}
// ADD BY HUDONG FOR WEB申込－取扱店担当者の追加 END

//2016/08/05 add by LiuChong for AutoComplete Start
function changValueNameMail(valueStr) {
	var index = 0;
	var nameMailStr = document.forms["A026Form"].elements["autoComNameMail"].value;
	var nameMailList = nameMailStr.split(';');
	
	if (valueStr != "" && valueStr != null) {
		for (var i = 0; i < nameMailList.length; i++) {
			var nameMailVal = nameMailList[i];
			var nameMail = nameMailVal.split(':');
			if (nameMail[0] == valueStr) {
				var ankJudgeResultNotice = nameMail[4];
				document.getElementById('userMailSpan').innerText = nameMail[1];
				$('input[name="a026vo01.storeUserId"]').val(nameMail[2]);
				//ログインユーザーのメール１を保存する
				$('input[name="a026vo01.userMail"]').data('orignalData', $('input[name="a026vo01.userMail"]').val());
				//担当者のメール１をセットする
				$('input[name="a026vo01.userMail"]').val(nameMail[1])
				//ログインユーザーのメール２を保存する
				$('input[name="a026vo01.userMail2"]').data('orignalData', $('input[name="a026vo01.userMail2"]').val());
				//担当者のメール２をセットする
				$('input[name="a026vo01.userMail2"]').val(nameMail[3]);
				if (ankJudgeResultNotice == "1") {
				    $('.gesecond-form-note-A003').hide();
					$('.gesecond-form-note-A03').show();
					$('#showKanryoInfo').show();
				} else {
					$('.gesecond-form-note-A03').hide();
					$('.gesecond-form-note-A003').show();
					$('#showKanryoInfo').hide();
					//"9"は、"0"、"1"以外の区分です、無意味です。
					ankJudgeResultNotice = "0";
				}
				//審査結果メール通知可能フラグ担当者を保存する
				$('input[name="a026vo01.ankJudgeResultNotice2"]').data('orignalData', $('input[name="a026vo01.ankJudgeResultNotice2"]').val());
				//審査結果メール通知可能フラグ担当者をセットする
				$('input[name="a026vo01.ankJudgeResultNotice2"]').val(ankJudgeResultNotice);
				
				if (trimSpace(nameMail[3]) != "" && nameMail[3] != null) {
					document.getElementById('userMail2Span').innerText = nameMail[3];
					$('dd#userMail2').show();
				} else {
					$('dd#userMail2').hide();
				}
				break;
			}
			index ++;
		}
		
		if (index == nameMailList.length) {
			if ($('input[name="a026vo01.ankJudgeResultNotice"]').val() == "1") {
				$('.gesecond-form-note-A03').show();
				$('.gesecond-form-note-A003').hide();
				$('#showKanryoInfo').show();
			} else {
				$('.gesecond-form-note-A03').hide();
				$('.gesecond-form-note-A003').show();
				$('#showKanryoInfo').hide();
			}
			$('input[name="a026vo01.ankJudgeResultNotice2"]').val('');
			//担当者IDをクリア
			$('input[name="a026vo01.storeUserId"]').val('');
			
			//ログインユーザーのメール１をリセットする
			$('input[name="a026vo01.userMail"]').val(document.forms["A026Form"].elements["a026vo01.userMailInit"].value);
			//ログインユーザーのメール２をリセットする
			$('input[name="a026vo01.userMail2"]').val(document.forms["A026Form"].elements["a026vo01.userMail2Init"].value);

			displayStoreUserMail();
			$('input.gesecond-button').val('登録済担当者検索').data('reset', 'N');
		}
	} else {
		document.getElementById('userMailSpan').innerText = userMailInit;
		if (trimSpace(userMail2Init) != "" && userMail2Init != null) {
			document.getElementById('userMail2Span').innerText = userMail2Init;
			$('dd#userMail2').show();
		} else {
			$('dd#userMail2').hide();
		}
	}
}

var Bind = function(object, fun) {
	return function() {
		return fun.apply(object, arguments);
	}
}
function getAbsoluteLeft(o) {
	oLeft = o.offsetLeft;
	while (o.offsetParent != null) {
		oParent = o.offsetParent;
		oLeft += oParent.offsetLeft;
		o = oParent;
	}
	return oLeft;
}
function getAbsoluteTop(o) {
	oTop = o.offsetTop;
	while (o.offsetParent != null) {
		oParent = o.offsetParent;
		oTop += oParent.offsetTop;
		o = oParent;
	}
	return oTop;
}
function AutoComplete(){
	this.obj=document.forms["A026Form"].elements["a026vo01.storeUserName"];
	this.autoObj=document.getElementById('auto');
	this.autoCloseObj=document.getElementById('autoClose');
	if(document.forms["A026Form"].elements["autoComName"] != null){
		var nameStr=document.forms["A026Form"].elements["autoComName"].value;
		var nameList=nameStr.split(';');
		this.value_arr=nameList;   
	}
	this.index=-1;         
	this.search_value=""; 
}
AutoComplete.prototype={

	    init: function(){
	        this.autoObj.style.width= this.obj.offsetWidth - 3 + 'px';
	        this.autoCloseObj.style.left = this.obj.offsetLeft + this.obj.offsetWidth + 'px';
	        this.autoCloseObj.style.top = this.autoObj.style.top;
	    },

	    deleteDIV: function(){
	        while(this.autoObj.hasChildNodes()){
	            this.autoObj.removeChild(this.autoObj.firstChild);
	        }
	        this.autoObj.className='auto_hidden';
	        this.autoCloseObj.style.display="none";
	    },

	    setValue: function(_this){
	        return function(){
	            _this.obj.value=this.seq;
	            _this.autoObj.className='auto_hidden';
	            _this.autoCloseObj.style.display="none";
	            changValueNameMail(_this.obj.value);
	        }      
	    },

	    hideDev: function(_this){
	        return function(){
	            var length = _this.autoObj.children.length;
	            for(var j=0;j < length; j++){
			
	                if(_this.autoObj.childNodes[j].className=='auto_onmouseover'){
	                    _this.obj.value = _this.autoObj.childNodes[j].innerHTML.replace('<STRONG>','').replace('</STRONG>','').replace('<strong>','').replace('</strong>','');
	                }
	            }
	            _this.autoObj.className='auto_hidden';
	            _this.autoCloseObj.style.display="none";
	            changValueNameMail(_this.obj.value);
	        }      
	    },

	    autoOnmouseover: function(_this,_div_index){
	        return function(){
	            _this.index=_div_index;
	            var length = _this.autoObj.children.length;
	            for(var j=0;j < length;j++){
	                if(j!=_this.index ){      
	                    _this.autoObj.childNodes[j].className='auto_onmouseout';
	                }else{
	                    _this.autoObj.childNodes[j].className='auto_onmouseover';
	                }
	            }
	        }
	    },
	    autoOnmouseout: function(_this){
	        return function(){
	            var length = _this.autoObj.children.length;
	            for(var j=0;j < length;j++){
	               _this.autoObj.childNodes[j].className='auto_onmouseout';
	            }
	        }
	    },
	    changeClassname: function(length){
	        for(var i=0;i < length;i++){
	            if(i!=this.index ){      
	                this.autoObj.childNodes[i].className='auto_onmouseout';
	            }else{
	                this.autoObj.childNodes[i].className='auto_onmouseover';
	                this.obj.value=this.autoObj.childNodes[i].seq;
	            }
	        }
	    }
	    ,
	    pressKey: function(event){
	        var length = this.autoObj.children.length;
	        if(event.keyCode==40){
	            ++this.index;
	            if(this.index>length){
	                this.index=0;
	            }else if(this.index==length){
	                this.obj.value=this.search_value;
	            }
	            this.changeClassname(length);
	        }
	        else if(event.keyCode==38){
	            this.index--;
	            if(this.index < -1){
	                this.index=length - 1;
	            }else if(this.index==-1){
	                this.obj.value=this.search_value;
	            }
	            this.changeClassname(length);
	        }
	        else if(event.keyCode==27){
	        	 this.autoObj.className="auto_hidden";
	        	 this.autoCloseObj.style.display="none";
	        }
	        else if(event.keyCode==13){
	        	var flag = 0;
	            for(var j=0;j < length;j++){
	                if(this.autoObj.childNodes[j].className=='auto_onmouseover'){     
	                    this.obj.value = this.autoObj.childNodes[j].innerHTML.replace('<STRONG>','').replace('</STRONG>','').replace('<strong>','').replace('</strong>','');
	                    flag = 1;
	                }
	            }
	            if(flag == 1){
	           	 this.autoObj.className="auto_hidden";
	           	 this.autoCloseObj.style.display="none";
	            }
	            this.index=-1;
	        }else{
	            this.index=-1;
	        }
	    },
	    start: function(event){
	        if(event.keyCode!=13 && event.keyCode!=38 && event.keyCode!=40){
	            this.init();
	            this.deleteDIV();
	            this.search_value=this.obj.value;
	            var valueArr=this.value_arr;
	            valueArr.sort();
	            if(this.obj.value.replace(/(^\s*)|(\s*$)/g,'')==""){ return; }
		    	try{ var reg = new RegExp("^"+this.obj.value,"i");}
	            catch (e){ return; }
	            var div_index=0;
	            for(var i=0;i < valueArr.length;i++){
	                if(reg.test(valueArr[i])||reg.test(valueArr[i].replace(' ','').replace('　',''))){
	                    var div = document.createElement("div");
	                    div.className="auto_onmouseout";
	                    div.seq=valueArr[i];
	                    div.onclick=this.setValue(this);
	                    div.onmouseover=this.autoOnmouseover(this,div_index);
	                    div.innerHTML=valueArr[i].replace(this.obj.value,"<strong>"+this.obj.value+"</strong>");
	                    this.autoObj.appendChild(div);
	                    this.autoObj.className="auto_show";
	                    this.autoCloseObj.style.display="block";
	                    div_index++;
	                }
	            }
	            if(div_index > 10){
	            	this.autoObj.style.height = '220px';
		        }else{
		        	this.autoObj.style.height = div_index * 22 + 'px';
		        }
	        }
	        this.autoObj.onmouseout=this.autoOnmouseout(this);
			this.autoObj.onblur=this.hideDev(this);
	        this.pressKey(event);
	        window.onresize=Bind(this,function(){this.init();});
	    }
	}
	//2016/08/05 add by LiuChong for AutoComplete End