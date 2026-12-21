// JavaScript Document

window.log = function(){
  log.history = log.history || [];
  log.history.push(arguments);
  arguments.callee = arguments.callee.caller;
  if(this.console) console.log( Array.prototype.slice.call(arguments) );
};

(function(b){function c(){}for(var d="assert,count,debug,dir,dirxml,error,exception,group,groupCollapsed,groupEnd,info,log,markTimeline,profile,profileEnd,time,timeEnd,trace,warn".split(","),a;a=d.pop();)b[a]=b[a]||c})(window.console=window.console||{});





/*************************************
* INDEX
*
* 1. jQuery.rollover
* 2. jquery.tile.js
* 3. js-url.js
* 4. jquery.easing.1.3.js
* 5. jquery.matchHeight.js
*
**************************************/

/**
 * jQuery.rollover
 *
 * @version    1.0.4
 * @author     Hiroshi Hoaki <info@rewish.jp>
 * @copyright  2010-2013 Hiroshi Hoaki
 * @license    The MIT License
 * @link       http://rewish.jp/blog/releases/jquery_rollover
 *
 * Usage:
 * jQuery(document).ready(function($) {
 *   // <img>
 *   $('#nav a img').rollover();
 *
 *   // <input type="img">
 *   $('form input:img').rollover();
 *
 *   // set suffix
 *   $('#nav a img').rollover('_over');
 * });
 */
jQuery.fn.rollover = function(suffix) {
    suffix = suffix || '_on';
    var check = new RegExp(suffix + '\\.\\w+$');
    return this.each(function() {
        var img = jQuery(this);
        var src = img.attr('src');
        if (check.test(src)) return;
        var _on = src.replace(/\.\w+$/, suffix + '$&');
        jQuery('<img>').attr('src', _on);
        img.hover(
            function() {
                img.attr('src', _on);
            },
            function() {
                img.attr('src', src);
            }
        );
    });
};






/**
 * Flatten height same as the highest element for each row.
 *
 * Copyright (c) 2011 Hayato Takenaka
 * Dual licensed under the MIT and GPL licenses:
 * http://www.opensource.org/licenses/mit-license.php
 * http://www.gnu.org/licenses/gpl.html
 * @author: Hayato Takenaka (http://urin.take-uma.net)
 * @version: 0.0.2
**/
;(function($) {
	$.fn.tile = function(columns) {
		var tiles, max, c, h, last = this.length - 1, s;
		if(!columns) columns = this.length;
		this.each(function() {
			s = this.style;
			if(s.removeProperty) s.removeProperty("height");
			if(s.removeAttribute) s.removeAttribute("height");
		});
		return this.each(function(i) {
			c = i % columns;
			if(c == 0) tiles = [];
			tiles[c] = $(this);
			h = tiles[c].height();
			if(c == 0 || h > max) max = h;
			if(i == last || c == columns - 1)
				$.each(tiles, function() { this.height(max); });
		});
	};
})(jQuery);


// js-url - URL繝代�繧ｵ繝ｼ
// https://github.com/websanova/js-url
////////////////////////
window.url=function(){function a(a){return!isNaN(parseFloat(a))&&isFinite(a)}return function(b,c){var d=c||window.location.toString();if(!b)return d;b=b.toString(),"//"===d.substring(0,2)?d="http:"+d:1===d.split("://").length&&(d="http://"+d),c=d.split("/");var e={auth:""},f=c[2].split("@");1===f.length?f=f[0].split(":"):(e.auth=f[0],f=f[1].split(":")),e.protocol=c[0],e.hostname=f[0],e.port=f[1]||("https"===e.protocol.split(":")[0].toLowerCase()?"443":"80"),e.pathname=(c.length>3?"/":"")+c.slice(3,c.length).join("/").split("?")[0].split("#")[0];var g=e.pathname;"/"===g.charAt(g.length-1)&&(g=g.substring(0,g.length-1));var h=e.hostname,i=h.split("."),j=g.split("/");if("hostname"===b)return h;if("domain"===b)return/^(([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])\.){3}([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])$/.test(h)?h:i.slice(-2).join(".");if("sub"===b)return i.slice(0,i.length-2).join(".");if("port"===b)return e.port;if("protocol"===b)return e.protocol.split(":")[0];if("auth"===b)return e.auth;if("user"===b)return e.auth.split(":")[0];if("pass"===b)return e.auth.split(":")[1]||"";if("path"===b)return e.pathname;if("."===b.charAt(0)){if(b=b.substring(1),a(b))return b=parseInt(b,10),i[0>b?i.length+b:b-1]||""}else{if(a(b))return b=parseInt(b,10),j[0>b?j.length+b:b]||"";if("file"===b)return j.slice(-1)[0];if("filename"===b)return j.slice(-1)[0].split(".")[0];if("fileext"===b)return j.slice(-1)[0].split(".")[1]||"";if("?"===b.charAt(0)||"#"===b.charAt(0)){var k=d,l=null;if("?"===b.charAt(0)?k=(k.split("?")[1]||"").split("#")[0]:"#"===b.charAt(0)&&(k=k.split("#")[1]||""),!b.charAt(1))return k;b=b.substring(1),k=k.split("&");for(var m=0,n=k.length;n>m;m++)if(l=k[m].split("="),l[0]===b)return l[1]||"";return null}}return""}}(),"undefined"!=typeof jQuery&&jQuery.extend({url:function(a,b){return window.url(a,b)}});


/*
 * jQuery Easing v1.3 - http://gsgd.co.uk/sandbox/jquery/easing/
 *
 * Uses the built in easing capabilities added In jQuery 1.1
 * to offer multiple easing options
 *
 * TERMS OF USE - jQuery Easing
 *
 * Open source under the BSD License.
 *
 * Copyright c 2008 George McGinley Smith
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without modification,
 * are permitted provided that the following conditions are met:
 *
 * Redistributions of source code must retain the above copyright notice, this list of
 * conditions and the following disclaimer.
 * Redistributions in binary form must reproduce the above copyright notice, this list
 * of conditions and the following disclaimer in the documentation and/or other materials
 * provided with the distribution.
 *
 * Neither the name of the author nor the names of contributors may be used to endorse
 * or promote products derived from this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND ANY
 * EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED WARRANTIES OF
 * MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE DISCLAIMED. IN NO EVENT SHALL THE
 *  COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL,
 *  EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE
 *  GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED
 * AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING
 *  NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED
 * OF THE POSSIBILITY OF SUCH DAMAGE.
 *
*/

// t: current time, b: begInnIng value, c: change In value, d: duration
jQuery.easing['jswing'] = jQuery.easing['swing'];

jQuery.extend( jQuery.easing,
{
    def: 'easeOutQuad',
    swing: function (x, t, b, c, d) {
        //alert(jQuery.easing.default);
        return jQuery.easing[jQuery.easing.def](x, t, b, c, d);
    },
    easeInQuad: function (x, t, b, c, d) {
        return c*(t/=d)*t + b;
    },
    easeOutQuad: function (x, t, b, c, d) {
        return -c *(t/=d)*(t-2) + b;
    },
    easeInOutQuad: function (x, t, b, c, d) {
        if ((t/=d/2) < 1) return c/2*t*t + b;
        return -c/2 * ((--t)*(t-2) - 1) + b;
    },
    easeInCubic: function (x, t, b, c, d) {
        return c*(t/=d)*t*t + b;
    },
    easeOutCubic: function (x, t, b, c, d) {
        return c*((t=t/d-1)*t*t + 1) + b;
    },
    easeInOutCubic: function (x, t, b, c, d) {
        if ((t/=d/2) < 1) return c/2*t*t*t + b;
        return c/2*((t-=2)*t*t + 2) + b;
    },
    easeInQuart: function (x, t, b, c, d) {
        return c*(t/=d)*t*t*t + b;
    },
    easeOutQuart: function (x, t, b, c, d) {
        return -c * ((t=t/d-1)*t*t*t - 1) + b;
    },
    easeInOutQuart: function (x, t, b, c, d) {
        if ((t/=d/2) < 1) return c/2*t*t*t*t + b;
        return -c/2 * ((t-=2)*t*t*t - 2) + b;
    },
    easeInQuint: function (x, t, b, c, d) {
        return c*(t/=d)*t*t*t*t + b;
    },
    easeOutQuint: function (x, t, b, c, d) {
        return c*((t=t/d-1)*t*t*t*t + 1) + b;
    },
    easeInOutQuint: function (x, t, b, c, d) {
        if ((t/=d/2) < 1) return c/2*t*t*t*t*t + b;
        return c/2*((t-=2)*t*t*t*t + 2) + b;
    },
    easeInSine: function (x, t, b, c, d) {
        return -c * Math.cos(t/d * (Math.PI/2)) + c + b;
    },
    easeOutSine: function (x, t, b, c, d) {
        return c * Math.sin(t/d * (Math.PI/2)) + b;
    },
    easeInOutSine: function (x, t, b, c, d) {
        return -c/2 * (Math.cos(Math.PI*t/d) - 1) + b;
    },
    easeInExpo: function (x, t, b, c, d) {
        return (t==0) ? b : c * Math.pow(2, 10 * (t/d - 1)) + b;
    },
    easeOutExpo: function (x, t, b, c, d) {
        return (t==d) ? b+c : c * (-Math.pow(2, -10 * t/d) + 1) + b;
    },
    easeInOutExpo: function (x, t, b, c, d) {
        if (t==0) return b;
        if (t==d) return b+c;
        if ((t/=d/2) < 1) return c/2 * Math.pow(2, 10 * (t - 1)) + b;
        return c/2 * (-Math.pow(2, -10 * --t) + 2) + b;
    },
    easeInCirc: function (x, t, b, c, d) {
        return -c * (Math.sqrt(1 - (t/=d)*t) - 1) + b;
    },
    easeOutCirc: function (x, t, b, c, d) {
        return c * Math.sqrt(1 - (t=t/d-1)*t) + b;
    },
    easeInOutCirc: function (x, t, b, c, d) {
        if ((t/=d/2) < 1) return -c/2 * (Math.sqrt(1 - t*t) - 1) + b;
        return c/2 * (Math.sqrt(1 - (t-=2)*t) + 1) + b;
    },
    easeInElastic: function (x, t, b, c, d) {
        var s=1.70158;var p=0;var a=c;
        if (t==0) return b;  if ((t/=d)==1) return b+c;  if (!p) p=d*.3;
        if (a < Math.abs(c)) { a=c; var s=p/4; }
        else var s = p/(2*Math.PI) * Math.asin (c/a);
        return -(a*Math.pow(2,10*(t-=1)) * Math.sin( (t*d-s)*(2*Math.PI)/p )) + b;
    },
    easeOutElastic: function (x, t, b, c, d) {
        var s=1.70158;var p=0;var a=c;
        if (t==0) return b;  if ((t/=d)==1) return b+c;  if (!p) p=d*.3;
        if (a < Math.abs(c)) { a=c; var s=p/4; }
        else var s = p/(2*Math.PI) * Math.asin (c/a);
        return a*Math.pow(2,-10*t) * Math.sin( (t*d-s)*(2*Math.PI)/p ) + c + b;
    },
    easeInOutElastic: function (x, t, b, c, d) {
        var s=1.70158;var p=0;var a=c;
        if (t==0) return b;  if ((t/=d/2)==2) return b+c;  if (!p) p=d*(.3*1.5);
        if (a < Math.abs(c)) { a=c; var s=p/4; }
        else var s = p/(2*Math.PI) * Math.asin (c/a);
        if (t < 1) return -.5*(a*Math.pow(2,10*(t-=1)) * Math.sin( (t*d-s)*(2*Math.PI)/p )) + b;
        return a*Math.pow(2,-10*(t-=1)) * Math.sin( (t*d-s)*(2*Math.PI)/p )*.5 + c + b;
    },
    easeInBack: function (x, t, b, c, d, s) {
        if (s == undefined) s = 1.70158;
        return c*(t/=d)*t*((s+1)*t - s) + b;
    },
    easeOutBack: function (x, t, b, c, d, s) {
        if (s == undefined) s = 1.70158;
        return c*((t=t/d-1)*t*((s+1)*t + s) + 1) + b;
    },
    easeInOutBack: function (x, t, b, c, d, s) {
        if (s == undefined) s = 1.70158;
        if ((t/=d/2) < 1) return c/2*(t*t*(((s*=(1.525))+1)*t - s)) + b;
        return c/2*((t-=2)*t*(((s*=(1.525))+1)*t + s) + 2) + b;
    },
    easeInBounce: function (x, t, b, c, d) {
        return c - jQuery.easing.easeOutBounce (x, d-t, 0, c, d) + b;
    },
    easeOutBounce: function (x, t, b, c, d) {
        if ((t/=d) < (1/2.75)) {
            return c*(7.5625*t*t) + b;
        } else if (t < (2/2.75)) {
            return c*(7.5625*(t-=(1.5/2.75))*t + .75) + b;
        } else if (t < (2.5/2.75)) {
            return c*(7.5625*(t-=(2.25/2.75))*t + .9375) + b;
        } else {
            return c*(7.5625*(t-=(2.625/2.75))*t + .984375) + b;
        }
    },
    easeInOutBounce: function (x, t, b, c, d) {
        if (t < d/2) return jQuery.easing.easeInBounce (x, t*2, 0, c, d) * .5 + b;
        return jQuery.easing.easeOutBounce (x, t*2-d, 0, c, d) * .5 + c*.5 + b;
    }
});

/*
 *
 * TERMS OF USE - EASING EQUATIONS
 *
 * Open source under the BSD License.
 *
 * Copyright c 2001 Robert Penner
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without modification,
 * are permitted provided that the following conditions are met:
 *
 * Redistributions of source code must retain the above copyright notice, this list of
 * conditions and the following disclaimer.
 * Redistributions in binary form must reproduce the above copyright notice, this list
 * of conditions and the following disclaimer in the documentation and/or other materials
 * provided with the distribution.
 *
 * Neither the name of the author nor the names of contributors may be used to endorse
 * or promote products derived from this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND ANY
 * EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED WARRANTIES OF
 * MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE DISCLAIMED. IN NO EVENT SHALL THE
 *  COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL,
 *  EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE
 *  GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED
 * AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING
 *  NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED
 * OF THE POSSIBILITY OF SUCH DAMAGE.
 *
 */






 /**
 * jquery-match-height 0.7.0 by @liabru
 * http://brm.io/jquery-match-height/
 * License: MIT
 */

 ;(function(factory) { // eslint-disable-line no-extra-semi
     'use strict';
     if (typeof define === 'function' && define.amd) {
         // AMD
         define(['jquery'], factory);
     } else if (typeof module !== 'undefined' && module.exports) {
         // CommonJS
         module.exports = factory(require('jquery'));
     } else {
         // Global
         factory(jQuery);
     }
 })(function($) {
     /*
     *  internal
     */

     var _previousResizeWidth = -1,
         _updateTimeout = -1;

     /*
     *  _parse
     *  value parse utility function
     */

     var _parse = function(value) {
         // parse value and convert NaN to 0
         return parseFloat(value) || 0;
     };

     /*
     *  _rows
     *  utility function returns array of jQuery selections representing each row
     *  (as displayed after float wrapping applied by browser)
     */

     var _rows = function(elements) {
         var tolerance = 1,
             $elements = $(elements),
             lastTop = null,
             rows = [];

         // group elements by their top position
         $elements.each(function(){
             var $that = $(this),
                 top = $that.offset().top - _parse($that.css('margin-top')),
                 lastRow = rows.length > 0 ? rows[rows.length - 1] : null;

             if (lastRow === null) {
                 // first item on the row, so just push it
                 rows.push($that);
             } else {
                 // if the row top is the same, add to the row group
                 if (Math.floor(Math.abs(lastTop - top)) <= tolerance) {
                     rows[rows.length - 1] = lastRow.add($that);
                 } else {
                     // otherwise start a new row group
                     rows.push($that);
                 }
             }

             // keep track of the last row top
             lastTop = top;
         });

         return rows;
     };

     /*
     *  _parseOptions
     *  handle plugin options
     */

     var _parseOptions = function(options) {
         var opts = {
             byRow: true,
             property: 'height',
             target: null,
             remove: false
         };

         if (typeof options === 'object') {
             return $.extend(opts, options);
         }

         if (typeof options === 'boolean') {
             opts.byRow = options;
         } else if (options === 'remove') {
             opts.remove = true;
         }

         return opts;
     };

     /*
     *  matchHeight
     *  plugin definition
     */

     var matchHeight = $.fn.matchHeight = function(options) {
         var opts = _parseOptions(options);

         // handle remove
         if (opts.remove) {
             var that = this;

             // remove fixed height from all selected elements
             this.css(opts.property, '');

             // remove selected elements from all groups
             $.each(matchHeight._groups, function(key, group) {
                 group.elements = group.elements.not(that);
             });

             // TODO: cleanup empty groups

             return this;
         }

         if (this.length <= 1 && !opts.target) {
             return this;
         }

         // keep track of this group so we can re-apply later on load and resize events
         matchHeight._groups.push({
             elements: this,
             options: opts
         });

         // match each element's height to the tallest element in the selection
         matchHeight._apply(this, opts);

         return this;
     };

     /*
     *  plugin global options
     */

     matchHeight.version = '0.7.0';
     matchHeight._groups = [];
     matchHeight._throttle = 80;
     matchHeight._maintainScroll = false;
     matchHeight._beforeUpdate = null;
     matchHeight._afterUpdate = null;
     matchHeight._rows = _rows;
     matchHeight._parse = _parse;
     matchHeight._parseOptions = _parseOptions;

     /*
     *  matchHeight._apply
     *  apply matchHeight to given elements
     */

     matchHeight._apply = function(elements, options) {
         var opts = _parseOptions(options),
             $elements = $(elements),
             rows = [$elements];

         // take note of scroll position
         var scrollTop = $(window).scrollTop(),
             htmlHeight = $('html').outerHeight(true);

         // get hidden parents
         var $hiddenParents = $elements.parents().filter(':hidden');

         // cache the original inline style
         $hiddenParents.each(function() {
             var $that = $(this);
             $that.data('style-cache', $that.attr('style'));
         });

         // temporarily must force hidden parents visible
         $hiddenParents.css('display', 'block');

         // get rows if using byRow, otherwise assume one row
         if (opts.byRow && !opts.target) {

             // must first force an arbitrary equal height so floating elements break evenly
             $elements.each(function() {
                 var $that = $(this),
                     display = $that.css('display');

                 // temporarily force a usable display value
                 if (display !== 'inline-block' && display !== 'flex' && display !== 'inline-flex') {
                     display = 'block';
                 }

                 // cache the original inline style
                 $that.data('style-cache', $that.attr('style'));

                 $that.css({
                     'display': display,
                     'padding-top': '0',
                     'padding-bottom': '0',
                     'margin-top': '0',
                     'margin-bottom': '0',
                     'border-top-width': '0',
                     'border-bottom-width': '0',
                     'height': '100px',
                     'overflow': 'hidden'
                 });
             });

             // get the array of rows (based on element top position)
             rows = _rows($elements);

             // revert original inline styles
             $elements.each(function() {
                 var $that = $(this);
                 $that.attr('style', $that.data('style-cache') || '');
             });
         }

         $.each(rows, function(key, row) {
             var $row = $(row),
                 targetHeight = 0;

             if (!opts.target) {
                 // skip apply to rows with only one item
                 if (opts.byRow && $row.length <= 1) {
                     $row.css(opts.property, '');
                     return;
                 }

                 // iterate the row and find the max height
                 $row.each(function(){
                     var $that = $(this),
                         style = $that.attr('style'),
                         display = $that.css('display');

                     // temporarily force a usable display value
                     if (display !== 'inline-block' && display !== 'flex' && display !== 'inline-flex') {
                         display = 'block';
                     }

                     // ensure we get the correct actual height (and not a previously set height value)
                     var css = { 'display': display };
                     css[opts.property] = '';
                     $that.css(css);

                     // find the max height (including padding, but not margin)
                     if ($that.outerHeight(false) > targetHeight) {
                         targetHeight = $that.outerHeight(false);
                     }

                     // revert styles
                     if (style) {
                         $that.attr('style', style);
                     } else {
                         $that.css('display', '');
                     }
                 });
             } else {
                 // if target set, use the height of the target element
                 targetHeight = opts.target.outerHeight(false);
             }

             // iterate the row and apply the height to all elements
             $row.each(function(){
                 var $that = $(this),
                     verticalPadding = 0;

                 // don't apply to a target
                 if (opts.target && $that.is(opts.target)) {
                     return;
                 }

                 // handle padding and border correctly (required when not using border-box)
                 if ($that.css('box-sizing') !== 'border-box') {
                     verticalPadding += _parse($that.css('border-top-width')) + _parse($that.css('border-bottom-width'));
                     verticalPadding += _parse($that.css('padding-top')) + _parse($that.css('padding-bottom'));
                 }

                 // set the height (accounting for padding and border)
                 $that.css(opts.property, (targetHeight - verticalPadding) + 'px');
             });
         });

         // revert hidden parents
         $hiddenParents.each(function() {
             var $that = $(this);
             $that.attr('style', $that.data('style-cache') || null);
         });

         // restore scroll position if enabled
         if (matchHeight._maintainScroll) {
             $(window).scrollTop((scrollTop / htmlHeight) * $('html').outerHeight(true));
         }

         return this;
     };

     /*
     *  matchHeight._applyDataApi
     *  applies matchHeight to all elements with a data-match-height attribute
     */

     matchHeight._applyDataApi = function() {
         var groups = {};

         // generate groups by their groupId set by elements using data-match-height
         $('[data-match-height], [data-mh]').each(function() {
             var $this = $(this),
                 groupId = $this.attr('data-mh') || $this.attr('data-match-height');

             if (groupId in groups) {
                 groups[groupId] = groups[groupId].add($this);
             } else {
                 groups[groupId] = $this;
             }
         });

         // apply matchHeight to each group
         $.each(groups, function() {
             this.matchHeight(true);
         });
     };

     /*
     *  matchHeight._update
     *  updates matchHeight on all current groups with their correct options
     */

     var _update = function(event) {
         if (matchHeight._beforeUpdate) {
             matchHeight._beforeUpdate(event, matchHeight._groups);
         }

         $.each(matchHeight._groups, function() {
             matchHeight._apply(this.elements, this.options);
         });

         if (matchHeight._afterUpdate) {
             matchHeight._afterUpdate(event, matchHeight._groups);
         }
     };

     matchHeight._update = function(throttle, event) {
         // prevent update if fired from a resize event
         // where the viewport width hasn't actually changed
         // fixes an event looping bug in IE8
         if (event && event.type === 'resize') {
             var windowWidth = $(window).width();
             if (windowWidth === _previousResizeWidth) {
                 return;
             }
             _previousResizeWidth = windowWidth;
         }

         // throttle updates
         if (!throttle) {
             _update(event);
         } else if (_updateTimeout === -1) {
             _updateTimeout = setTimeout(function() {
                 _update(event);
                 _updateTimeout = -1;
             }, matchHeight._throttle);
         }
     };

     /*
     *  bind events
     */

     // apply on DOM ready event
     $(matchHeight._applyDataApi);

     // update heights on load and resize events
     $(window).bind('load', function(event) {
         matchHeight._update(false, event);
     });

     // throttled update heights on resize events
     $(window).bind('resize orientationchange', function(event) {
         matchHeight._update(true, event);
     });

 });