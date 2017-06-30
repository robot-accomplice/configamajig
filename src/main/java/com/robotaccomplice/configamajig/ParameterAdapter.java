/*
 * Copyright 2016 Jonathan Machen <jon.machen@robotaccomplice.com>.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.robotaccomplice.configamajig;

import java.util.HashMap;
import java.util.Map;
import javax.xml.bind.annotation.adapters.XmlAdapter;

/**
 * A marshaling/unmarshaling utility class for the basic "parameter" type configuration element
 * 
 * @author Jonathan Machen {@literal <jon.machen@robotaccomplice.com>}
 */
public class ParameterAdapter extends XmlAdapter<Parameter [], Map<String,String>>{

    /**
     * Derive a Map object from the source parameter list
     * 
     * @param params A parameter array from which you want to derive a standard Java Map
     * @return The map
     */
    @Override
    public Map<String,String> unmarshal( Parameter [] params ) {
        Map<String,String> map = new HashMap<>();
        
        if( params != null ) {
            for( Parameter p : params ) {
                map.put( p.key, p.value );
            }
        }
        
        return map;
    }

    /**
     * Marshals a {@literal Map<String, String>} to a ParameterList object
     * @param map A Map from which you would like to derive a ParameterList
     * @return The ParameterList
     */
    @Override
    public Parameter [] marshal( Map<String, String> map ) {
        Parameter [] params = null;
        
        if( map != null ) {
            params = new Parameter[ map.size() ];
            
            int i = 0;
            for( String key : map.keySet() ) {
                Parameter p = new Parameter( key, map.get( key ) );
                params[i++] = p;
            }
        }
        
        return params;
    }
}
