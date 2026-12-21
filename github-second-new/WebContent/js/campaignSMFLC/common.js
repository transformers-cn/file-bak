
var APP = APP || {};
APP.GLOBAL = {
	isOLDIE: false,
	isSP: false,
	isTABLET: false,
	isPC: false,
	isSP_VIEW: false,
	SCRL_TOP: 0,
	TIME: null,
	VIEW_PORT: null,
	UA: navigator.userAgent,

	init : function(){
		var A = this;

		// isOLDIE
		if(A.UA.search(/msie [6.]|msie [7.]|msie [8.]/i) !=-1){
			A.isOLDIE = true;
			$('body').addClass('is-oldie');
		}else if(A.UA.search(/msie [9.]/i) !=-1){
			$('body').addClass('is-ie9');
		}

		// 蜷�ｨｮ繝�ヰ繧､繧ｹ蛻､螳� & meta viewport譖ｸ縺崎ｾｼ縺ｿ
		//////////////////////
		if(A.UA.search(/iphone/i) !=-1 || A.UA.search(/ipod/i) !=-1 || ( A.UA.search(/android/i) !=-1 && A.UA.search(/mobile/i) !=-1)){
		// 繧ｹ繝槭�蛻､螳�
			A.isSP = true;
			$('body').addClass('is-sp');

		}else if(A.UA.search(/ipad/i) !=-1 || A.UA.search(/android/i) !=-1){
		// 繧ｿ繝悶Ξ繝�ヨ蛻､螳�
			A.isTABLET = true;
			$('meta[name="viewport"]').remove();
			$('head').append('<meta name="viewport" content="width=1000">');
			$('body').addClass('is-tb');
		}else{
		// PC蛻､螳�
			A.isPC = true;
			$('body').addClass('is-pc');
		}


		// output_VIEW_PORT
		var output_VIEW_PORT = function(){
			$(window).resize(function(){
				if(A.isOLDIE){
					A.VIEW_PORT = document.body.clientWidth;// IE8莉･荳狗畑
				}else{
					A.VIEW_PORT = window.innerWidth;// 縺昴�莉悶ヶ繝ｩ繧ｦ繧ｶ逕ｨ
				}
			}).trigger('resize');
		};
		output_VIEW_PORT();


		// output_SCRL_TOP
		var output_SCRL_TOP = function() {
			$(document).scroll(function() {
				A.SCRL_TOP = ($('body').scrollTop() || $('html').scrollTop());
			}).trigger('scroll');
		};
		output_SCRL_TOP();


		// output_isSP_VIEW
		var output_isSP_VIEW = function(){
			var BREAK_POINT = 750;

			$(window).on('resize', function(){
				if( !A.isOLDIE && A.VIEW_PORT <= BREAK_POINT ){
					A.isSP_VIEW = true;
				}else{
					A.isSP_VIEW = false;
				}

			}).trigger('resize');
		};
		output_isSP_VIEW();


		var pagetop = function(){
			// 繝壹�繧ｸ蜀�せ繧ｯ繝ｭ繝ｼ繝ｫ
			$('#tpl-pagetop a').on('click',function(){

				$('html,body').stop().animate({ scrollTop: 0 },500,'easeOutExpo');
				return false;
			});
		};
		pagetop();



		///////////////////////////////////
		/////
		/////	global nav fixed
		/////
		///////////////////////////////////

		var gnavFixed = function(){
			var $header = $('#tpl-header');
			//var gnavPos = $header.offset().top;


			$(window).on('resize load', function(){

				if(APP.GLOBAL.isSP_VIEW){
					//SP
				}else{
					//PC
					$(window).on('scroll', function(){
						var scrTop = $(window).scrollTop();
						//console.log(scrTop);

						if(scrTop > 0) {
							$header.addClass('fixed');
						}else {
							$header.removeClass('fixed');
						}
					});
				}
			}).trigger('resize');

		};
		gnavFixed();


		






		//////////////////////////////////////
		//
		// smooth scroll [velocity.js]
		//
		//////////////////////////////////////
		var smoothScroll = function(){


			$(window).on('resize load', function(){
				if(APP.GLOBAL.isSP_VIEW){
					//SP
					offsetVal = -55;
				}else{
					//PC
					offsetVal = -80;
				}
			}).trigger('resize');


			$('a[href^=#]').on('click', function () {

					var href = $(this).attr("href").replace('/',''),
					target = $(href === "#" || href === "" ? 'html' : href);

					target.velocity("scroll", { duration: 1400, offset: offsetVal, easing: "easeOutCubic" });

					return false;
			});

		};
		smoothScroll();


		//////////////////////////////////////
		//
		// sp menu
		//
		//////////////////////////////////////

		var spMenu = function(){

			$(window).on('resize load', function(){
				$('#sp-menu a').off();
				$('#sp-gnav-close a').off();

				if(APP.GLOBAL.isSP_VIEW){
					//SP
					var $MenuBtn = $('#sp-menu a');
					var $closeBtn = $('#sp-gnav-close a');

					$MenuBtn.on('click',function(){
						$(this).toggleClass('active');
						$('#gnav').toggleClass('open');

						var menuFlag = $(this).hasClass('active');
						if(menuFlag) {
							$('body').prepend('<div class="overlay"></div>');
						}else {
							$('.overlay').remove();
						}
						return false;
					});

					$closeBtn.on('click', function(){
						$('#gnav').removeClass('open');
						$MenuBtn.removeClass('active');
						$('.overlay').remove();

						return false;
					});
				}else{
					//PC
					$('#sp-menu a').removeClass('active');
					$('#gnav').removeClass('open');
					$('.overlay').remove();
				}
			}).trigger('resize');




		};
		spMenu();




	///////////////////////////////////
	/////
	/////	pagetop
	/////
	///////////////////////////////////

	var pageTop = function(){
		var trig = 100;
		var $pagetop = $('#pagetop');

		$(window).on('scroll', function(){
			var scrTop = $(window).scrollTop();

			if(scrTop > trig) {
				$pagetop.fadeIn();
			}else {
				$pagetop.fadeOut();
			}
		});
	};
	pageTop();


	///////////////////////////////////
	/////
	/////	footer accordion
	/////
	///////////////////////////////////

	var footer_accordion = function(){

		$(window).on('resize load', function(){

			$('.footer-sitemap .acdn .actrig').off();

			if(APP.GLOBAL.isSP_VIEW){
				//SP
				var $trgAcdn = $('.footer-sitemap .actrig');
				$trgAcdn.on('click', function(){
					$(this).toggleClass('on');
					$(this).nextAll('.acconts').toggleClass('open');
					return false;
				});
			}else{
				//PC
				$('.footer-sitemap .acdn .actrig').removeClass('on');
				$('.footer-sitemap .acdn .acconts').removeClass('open');
			}
		}).trigger('resize');




	};
	footer_accordion();



	//////////////////////////////////////
	//
	// side nav current
	//
	//////////////////////////////////////

	var navCurrt = function(){
		var path = location.pathname;
		var flag = $('.side-nav-conrtents').length;

		$('.side-nav-conrtents a').each(function(){
			var _href = $(this).attr('href');

			if(flag) {
				if(path == _href) {
					$(this).parent('dd').addClass('current');
				}
			}

		});
	};
	navCurrt();




	}
};


// 迚ｹ螳喞lass縺ｧ逋ｺ轣ｫ縺吶ｋ縺雁ｽｹ遶九■邉ｻ
////////////////////////
APP.CLASS_UTIL = {
	init: function(){

		// hover_opacity
		if( !APP.GLOBAL.isOLDIE ){
			var hover_opacity = function(){
				$(".hover-opacity").hover(function(){
					$(this)	.css("opacity","0.75");
				},function(){
					$(this)	.css("opacity","1.00");
				});
			};
			hover_opacity();
		}

	}
};



$(function(){
	APP.GLOBAL.init();
	APP.CLASS_UTIL.init();


	///// hoverlay
	$('a.hoverlay-Btn').hover(function(){
		$(this).prepend('<div class="hoverlay"></div>');
		$(this).find('.hoverlay').stop().animate({
			opacity: 0.3
		});

	},function(){
		$(this).find('.hoverlay').stop().animate({
			opacity: 0
		}, function(){
			$(this).remove();
		});
		//$(this).find('.hoverlay').remove();

	});


	///// hero image
	var $imgBox = $('#hero .key-v-img');
	var $pnlBox = $('#hero .pannel');

	var imgFlag = $('#hero').hasClass('noImage');
	var topFlag = $('#hero').hasClass('top');

	$(window).on('resize load', function(){

		if(APP.GLOBAL.isSP_VIEW){
			//SP
			if(!imgFlag && !topFlag){
				var spimgPath = $('#hero .key-v-img .spImg img').attr('src');
				$imgBox.css('background-image','url('+spimgPath+')');
			}else if(topFlag){
				$pnlBox.each(function(){
					var pnl_spimgPath = $(this).find('.spImg img').attr('src');
					$(this).find('.key-v-img').css('background-image','url('+pnl_spimgPath+')');
				});
			}

			//$imgBox.css('background-image','url('+spimgPath+')');

		}else{
			//PC
			if(!imgFlag && !topFlag){
				var pcimgPath = $('#hero .key-v-img .pcImg img').attr('src');
				$imgBox.css('background-image','url('+pcimgPath+')');
			}else if(topFlag){
				$pnlBox.each(function(){
					var pnl_pcimgPath = $(this).find('.pcImg img').attr('src');
					$(this).find('.key-v-img').css('background-image','url('+pnl_pcimgPath+')');
				});
			}
			//$imgBox.css('background-image','url('+pcimgPath+')');
		}
	}).trigger('resize');



	///// background-size IE8
	$("#hero .key-v, .fixed-bg").css({backgroundSize: "cover"});

});