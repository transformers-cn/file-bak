function doDel(userId,ankEmail){
	if (!confirm("一度削除すると元に戻すことができなくなります。本当に削除しますか？")) {
		return;
	}
	loadingWrapper();
	document.forms["A018Form"].elements["mode"].value = "logicDel";
	document.forms["A018Form"].elements["userId"].value = userId;
	document.forms["A018Form"].elements["userEmail"].value = ankEmail;
	document.forms["A018Form"].submit();
	$(window).unload(function(){
		$("#loading").remove();
	});
}

function doSearch() {
	//エラー表示を削除
	$("p.gesecond-error").remove();
	$("body *").removeClass("gesecond-error");
	loadingWrapper();
	document.forms["A018Form"].elements["mode"].value = "SEL";
	document.forms["A018Form"].submit();
	$(window).unload(function(){
		$("#loading").remove();
	});
}