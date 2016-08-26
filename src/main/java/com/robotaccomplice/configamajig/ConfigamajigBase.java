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

import java.io.File;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

/**
 *
 * @author Jon
 */
public abstract class ConfigamajigBase {
    
    private final static Logger LOG = LogManager.getLogger(ConfigamajigBase.class );
    
    private String _sourceFile;

    /**
     * force concrete implementations to implement their own equals
     *
     * @param o
     * @return
     */
    @Override
    public abstract boolean equals( Object o );

    /**
     * necessary in order to do proper equals( Object o ) evaluations
     *
     * @return
     */
    @Override
    public abstract int hashCode();

    /**
     *
     * @return
     */
    public String getSourceFile() {
        return _sourceFile;
    }

    /**
     *
     * @param sourceFile
     */
    public void setSourceFile( String sourceFile ) {
        _sourceFile = sourceFile;
    }

    /**
     *
     * @param fileName
     * @return
     * @throws JAXBException
     */
    public File toXmlFile( String fileName ) throws JAXBException {
        LOG.fatal( "Saving ConfigSet to file: \"" + fileName + "\"" );
        JAXBContext jc = JAXBContext.newInstance( this.getClass() );
        
        File f = new File( fileName );
        
        Marshaller m = jc.createMarshaller();
        m.setProperty( Marshaller.JAXB_FORMATTED_OUTPUT, true );
        m.marshal( this, f );
        
        return f;
    }

    /**
     *
     * @param <T>
     * @param T
     * @return
     */
    public static <T extends ConfigamajigBase> T fromXmlFile( Class T ) {
        if( System.getProperty( "config.file" ) == null ) {
            throw new RuntimeException( "config.file property not specified!" );
        }
        
        return fromXmlFile( T, System.getProperty( "config.file" ) );
    }

    /**
     *
     * @param <T>
     * @param T
     * @param fileName
     * @return
     */
    public static <T extends ConfigamajigBase> T fromXmlFile( Class T, String fileName ) {
        LOG.fatal( "Loading ConfigSet from file \"{}\" as Class \"{}\"", 
                fileName, T.getName() );
        
        try {
            File file = new File( fileName );
            
            if( file.exists() && file.canRead() ) {
                JAXBContext jc = JAXBContext.newInstance( T );
                Unmarshaller u = jc.createUnmarshaller();
                T config = ( T ) u.unmarshal( file );
                config.setSourceFile( file.getAbsolutePath() );
                return config;
            } else {
                throw new RuntimeException( "Config is null for filename " + fileName );
            }
        } catch( JAXBException je ) {
            throw new RuntimeException( "Unable to load configuration file: \"" + 
                    fileName + "\" - " + je.getMessage(), je );
        }
    }
}
