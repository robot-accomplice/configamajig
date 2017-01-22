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
 *
 * @author Jon
 */
public abstract class ConfigamajigBase implements Configamajig {
    
    private String _sourceFilename;
    private File _sourceFile;

    /**
     * encourages concrete implementations to implement their own equals
     *
     * @param o
     * @return the results of the equals evaluation as a boolean
     */
    @Override
    public abstract boolean equals( Object o );

    /**
     * necessary in order to do proper equals( Object o ) evaluations
     *
     * @return the hashcode as an int
     */
    @Override
    public abstract int hashCode();

    /**
     *
     * @return The configuration source filename as a String
     */
    @Override
    public String getSourceFilename() {
        return _sourceFilename;
    }
    
    /**
     * 
     * @return return The configuration source file as a File object
     */
    @Override
    public File getSourceFile() {
        return _sourceFile;
    }

    /**
     *
     * @param sourceFilename The source configuration filename as a String
     */
    @Override
    public void setSourceFilename( String sourceFilename ) {
        _sourceFilename = sourceFilename;
    }
    
    /**
     * 
     * @param file The source configuration file as a File object
     */
    @Override
    public void setSourceFile( File file ) {
        _sourceFile = file;
    }

    /**
     *
     * @param filename The target name for the toXmlFile operation, specified as a String
     * 
     * @return
     * @throws com.robotaccomplice.configamajig.ConfigException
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
