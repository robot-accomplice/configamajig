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

/**
 * A partial implementation of the Configamajig interface.  Includes some simple
 * utility methods
 * 
 * @author Jonathan Machen {@literal <jon.machen@robotaccomplice.com>}
 */
public abstract class ConfigamajigBase implements Configamajig {
    
    private String _sourceFilename;
    private File _sourceFile;
    
    /**
     * Returns the name of the xml configuration file
     * @return The configuration source filename as a String
     */
    @Override
    public String getSourceFilename() {
        return _sourceFilename;
    }
    
    /**
     * Returns a File object representing the xml configuration file
     * @return return The configuration source file as a File object
     */
    @Override
    public File getSourceFile() {
        return _sourceFile;
    }

    /**
     * Sets the xml configuration file name
     * @param sourceFilename The source configuration filename as a String
     */
    @Override
    public void setSourceFilename( String sourceFilename ) {
        _sourceFilename = sourceFilename;
    }
    
    /**
     * Sets the xml configuration file as a File object
     * @param file The source configuration file as a File object
     */
    @Override
    public void setSourceFile( File file ) {
        _sourceFile = file;
    }
    
    /**
     * an over-rideable method that provides a generic way of performing implementation specific configuration validation
     * @throws com.robotaccomplice.configamajig.ConfigException
     */
    @Override
    public void validate() throws ConfigException {
        // do nothing
    }

    /**
     * Creates a file of the specified name and Marshals the current configuration object to that file
     * @param filename The target name for the toXmlFile operation, specified as a String
     * 
     * @return A file object based on the provided file name
     * @throws com.robotaccomplice.configamajig.ConfigException A Configamajig specific exception wrapper around any JAXBException
     */
    @Override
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
}
