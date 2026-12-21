jQuery(function($) {
	$("#business-assist-img").hover(function() {
		$("#business-assist-div").popover('show');
	}, function() {
//		$("#business-assist-div").popover('hide');
	});
	
	$("#gesecond-top-main-menu-05").mouseleave(function() {
		$("#business-assist-div").popover('hide');
	});
	
	$('body').on('click', function (e) {
	    if ($(e.target).data('toggle') !== 'popover'
	        && $(e.target).parents('.popover.in').length === 0) { 
	        $('[data-toggle="popover"]').popover('hide');
	    }
	});
});
