/**
* 
* File Name: Google_Analytics_Campaign.js (グーグルアナリティクス共通)
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/01/14		shanyi		新規作成
*	
**/


(function(i,s,o,g,r,a,m){
	i['GoogleAnalyticsObject']=r;i[r]=i[r]||function(){
	(i[r].q=i[r].q||[]).push(arguments)},i[r].l=1*new Date();a=s.createElement(o),
	m=s.getElementsByTagName(o)[0];a.async=1;a.src=g;m.parentNode.insertBefore(a,m)
	})
	
(window,document,'script','//www.google-analytics.com/analytics.js','ga');

//DEVした用
//ga('create', 'UA-41515530-22', 'ge.com');

//SITとUATした用
//ga('create', 'UA-41515530-2', 'ge.com');

//本番した用
ga('create', 'UA-41515530-3', 'auto');	
			
//ページ訪問登録
	ga('send', 'pageview',{
		'page' : document.title,
		'title': location.search.replace('?','') + "||" + document.title
	});
//	alert(location.search.replace('?',''));

$(function(){
	//共通イベント送付
	$(".googleEventBtnClick").click(function(){
		
		ga('send', 'event',"SECOND PLUSログインへのリンクをクリック",{'page' : document.title,
				'title': "SearchKey" + "=" + $(".SearchKey").val() + "&" + "Forward" + "=" + $(".Forward").val() + "||" + document.title
			});
		// 2018/10/16 mod by gaoyangyang for 社名変更 Start
//		ga('send', 'pageview',{
//			'page' : "ログイン | SMFLキャピタル SECOND PLUS",
//			'title': "SearchKey" + "=" + $(".SearchKey").val() + "&" + "Forward" + "=" + $(".Forward").val() + "||" + "ログイン | SMFLキャピタル SECOND PLUS"
//		});
		ga('send', 'pageview',{
			'page' : "ログイン | 三井住友ファイナンス＆リース SECOND PLUS",
			'title': "SearchKey" + "=" + $(".SearchKey").val() + "&" + "Forward" + "=" + $(".Forward").val() + "||" + "ログイン | 三井住友ファイナンス＆リース SECOND PLUS"
		});
		// 2018/10/16 mod by gaoyangyang for 社名変更 End
		
	});
	
});

