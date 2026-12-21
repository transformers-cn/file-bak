//
//
//

if (!window.console) {
	window.console = {
		log : function() {
		}
	};
}

if (typeof window.com !== 'object') {
	window.com = {};
}

if (typeof window.com.ge !== 'object') {
	window.com.ge = {};
}

if (typeof window.com.ge.japan !== 'object') {
	window.com.ge.japan = {};
}

(function(gej, undefined) {

	var version_number = '1.0.0';

	gej.config = {
		version : version_number,
		context_path : '',
		scripts_root_url : (function() {
			var url = "";
			var scripts = document.getElementsByTagName("script");
			var i = scripts.length;
			var r = new RegExp('(.*\\/)com\\.ge\\.japan-' + version_number.replace(/\./g, '\\.') + '\\.js');
			while (i--) {
				var match = scripts[i].src.match(r);
				if (match) {
					url = match[1];
					break;
				}
			}
			return url;
		})()
	};

}(com.ge.japan));
