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
 *
 * @author Jon
 */
public class ParameterAdapter extends XmlAdapter<ParameterList, Map<String,String>>{

    /**
     * 
     * @param pl
     * @return
     * @throws Exception 
     */
    @Override
    public Map<String,String> unmarshal( ParameterList pl ) throws Exception {
        Map<String,String> map = new HashMap<>();
        
        if( pl != null ) {
            pl.param.stream().forEach( ( p ) -> {
                map.put( p.key, p.value );
            } );
        }
        
        return map;
    }

    /**
     * 
     * @param m
     * @return
     * @throws Exception 
     */
    @Override
    public ParameterList marshal( Map<String, String> m ) throws Exception {
        ParameterList pl = new ParameterList();
        
        if( m != null ) {
            m.entrySet().stream().map( ( e ) -> {
                Parameter p = new Parameter();
                p.key = e.getKey();
                p.value = e.getValue();
                return p;
            } ).forEach( ( p ) -> {
                pl.param.add( p );
            } );
        }
        
        return pl;
    }
}
