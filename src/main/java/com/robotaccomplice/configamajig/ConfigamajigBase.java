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

/**
 *
 * @author Jon
 */
public abstract class ConfigamajigBase {
    
    private String _sourceFilename;
    private File _sourceFile;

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
    public String getSourceFilename() {
        return _sourceFilename;
    }
    
    /**
     * 
     * @return 
     */
    public File getSourceFile() {
        return _sourceFile;
    }

    /**
     *
     * @param sourceFilename
     */
    public void setSourceFilename( String sourceFilename ) {
        _sourceFilename = sourceFilename;
    }
    
    /**
     * 
     * @param file 
     */
    public void setSourceFile( File file ) {
        _sourceFile = file;
    }

    /**
     *
     * @param filename
     * @return
     * @throws com.robotaccomplice.configamajig.ConfigException
     */
    public File toXmlFile( String filename ) throws ConfigException {
        File f = new File( filename );

        try {
            JAXBContext jc = JAXBContext.newInstance( this.getClass() );

            Marshaller m = jc.createMarshaller();
            m.setProperty( Marshaller.JAXB_FORMATTED_OUTPUT, true );
            m.marshal( this, f );
        } catch( JAXBException je ) {
            throw new ConfigException( "Serialization failed due to a JAXB exception: " +
                    je.getMessage(), je );
        }
        
        return f;
    }

    /**
     * Will pull the configuration file of the specified class based on a file
     * path specified as system property "config.file"
     * 
     * @param <T>
     * @param T
     * @return
     * @throws com.robotaccomplice.configamajig.ConfigException
     */
    public static <T extends ConfigamajigBase> T fromXmlFile( Class T ) 
            throws ConfigException {
        if( System.getProperty( "config.file" ) == null ) {
            throw new RuntimeException( "config.file property not specified!" );
        }
        
        return fromXmlFile( T, System.getProperty( "config.file" ) );
    }
    
    /**
     * 
     * @param <T>
     * @param T
     * @param filename
     * @return 
     * @throws com.robotaccomplice.configamajig.ConfigException 
     */
    public static <T extends ConfigamajigBase> T fromXmlFile( Class T, String filename ) 
            throws ConfigException {
        return fromXmlFile( T, new File( filename ) );
    }

    /**
     *
     * @param <T>
     * @param T
     * @param file
     * @return
     * @throws com.robotaccomplice.configamajig.ConfigException
     */
    public static <T extends ConfigamajigBase> T fromXmlFile( Class T, 
            File file ) throws ConfigException {
        String filename = file.getAbsolutePath();
        
        try {
            if( file.exists() && file.canRead() ) {
                JAXBContext jc = JAXBContext.newInstance( T );
                Unmarshaller u = jc.createUnmarshaller();
                T config = ( T ) u.unmarshal( file );
                config.setSourceFilename( file.getAbsolutePath() );
                config.setSourceFile( file );
                return config;
            } else {
                throw new ConfigException( "Config is null for filename " + filename );
            }
        } catch( JAXBException je ) {
            throw new ConfigException( "Unable to load configuration file: \"" + 
                    filename + "\" - " + je.getMessage(), je );
        }
    }
}
