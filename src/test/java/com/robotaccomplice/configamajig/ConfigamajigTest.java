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
import java.util.Objects;
import javax.xml.bind.annotation.*;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

/**
 *
 * @author jmachen
 */
@XmlRootElement( name="config" )
@XmlAccessorType( XmlAccessType.NONE  ) // prevents duplicates of attribute flagged fields
public class ConfigamajigTest extends ConfigamajigBase {

    @XmlElement( name = "port-name" )
    private String _portName;

    @XmlElement( name = "port-speed" )
    private int _portSpeed;

    @XmlElement( name = "data-bits" )
    private int _dataBits;

    @XmlElement( name = "parity" )
    private int _parity;
    
    @XmlElement( name = "params" )
    @XmlJavaTypeAdapter( ParameterAdapter.class )
    private HashMap<String,String> _params;

    /**
     *
     * @return
     */
    public String getPortName() {
        return _portName;
    }

    /**
     *
     * @param portName
     */
    public void setPortName( String portName ) {
        this._portName = portName;
    }

    /**
     *
     * @return
     */
    public int getPortSpeed() {
        return _portSpeed;
    }

    /**
     *
     * @param portSpeed
     */
    public void setPortSpeed( int portSpeed ) {
        this._portSpeed = portSpeed;
    }

    /**
     *
     * @return
     */
    public int getDataBits() {
        return _dataBits;
    }

    /**
     *
     * @param dataBits
     */
    public void setDataBits( int dataBits ) {
        this._dataBits = dataBits;
    }

    /**
     *
     * @return
     */
    public int getParity() {
        return _parity;
    }

    /**
     *
     * @param parity
     */
    public void setParity( int parity ) {
        this._parity = parity;
    }
    
    /**
     * 
     * @param params 
     */
    public void setParams( HashMap<String,String> params ) {
        this._params = params;
    }
    
    /**
     * 
     * @return 
     */
    public HashMap<String,String> getParams() {
        return this._params;
    }

    /**
     *
     * @param o
     * @return
     */
    @Override
    public boolean equals( Object o ) {
        boolean equals = false;

        if( o instanceof ConfigamajigTest ) {
            ConfigamajigTest cs = ( ConfigamajigTest ) o;

            equals = cs.getPortName().equals( this.getPortName() );
            equals = equals && ( cs.getPortSpeed() == this.getPortSpeed() );
            equals = equals && ( cs.getDataBits() == this.getDataBits() );
            equals = equals && ( cs.getParity() == this.getParity() );
            equals = equals && ( cs.getParams().equals( this.getParams() ) );
        }

        return equals;
    }

    /**
     *
     * @return
     */
    @Override
    public int hashCode() {
        int hash = 5;
        hash = 79 * hash + Objects.hashCode( this._portName );
        hash = 79 * hash + this._portSpeed;
        hash = 79 * hash + this._dataBits;
        hash = 79 * hash + this._parity;
        return hash;
    }
    
    /**
     * 
     * @return 
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        
        sb.append( "\ndataBits  = " ).append( this._dataBits );
        sb.append( "\nparity    = " ).append( this._parity );
        sb.append( "\nportName  = " ).append( this._portName );
        sb.append( "\nportSpeed = " ).append( this._portSpeed );
        
        sb.append( "\nparams = " );
        _params.keySet().forEach( ( key ) -> {
            sb.append( "\n\t" ).append( key ).append( " : " ).append( _params.get( key ) );
        } );
        
        return sb.toString();
    }
}
