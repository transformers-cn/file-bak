package org.apache.struts.taglib.bean;  
  
public class TextTag extends org.apache.struts.taglib.html.TextTag {    
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	protected String autocomplete;    
    public String getAutocomplete() {    
        return autocomplete;    
    }    
    public void setAutocomplete(String autocomplete) {    
        this.autocomplete = autocomplete;    
    }   
    public void prepareOtherAttributes(StringBuffer sb) {    
        if (autocomplete != null) {    
            sb.append("autocomplete=\""+autocomplete+"\"");    
        }    
    }    
}    