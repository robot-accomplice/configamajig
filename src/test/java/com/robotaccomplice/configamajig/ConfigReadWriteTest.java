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
import java.io.IOException;
import java.util.ArrayList;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import javax.xml.bind.JAXBException;
import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

/**
 *
 * @author jmachen
 */
public class ConfigReadWriteTest extends TestCase {

    final static Logger LOG = LogManager.getLogger( ConfigReadWriteTest.class );

    /**
     * Create the test case
     *
     * @param testName name of the test case
     */
    public ConfigReadWriteTest( String testName ) {
        super( testName );
    }

    /**
     * @return the suite of tests being tested
     */
    public static Test suite() {
        return new TestSuite( ConfigReadWriteTest.class );
    }

    /**
     *
     * @throws IOException
     * @throws javax.xml.bind.JAXBException
     */
    public void testJBConfigWriteAndRead() throws IOException, JAXBException {
        System.out.println( "*** JAXB config file test" );
        File testXml = new File( "test-jb.xml" );
        
        if( testXml.exists() ) testXml.delete();
        
        testXml.createNewFile();
        
        ConfigamajigTest config = new ConfigamajigTest();
        config.setPortName( "COM3" );
        config.setPortSpeed( 38400 );
        config.setDataBits( 8 );
        config.setParity( 0 );
        config.toXmlFile( testXml.getAbsolutePath() );

        ConfigamajigTest config2 = ConfigamajigTest.fromXmlFile(ConfigamajigTest.class, testXml.getAbsolutePath() );
        
        System.out.println( "*** to file: " );
        System.out.println( config.toString() );
        
        System.out.println( "*** from file: " );
        System.out.println( config2.toString() );
        
        assertTrue( config.equals( config2 ) );
        System.out.println( "config contents are equivalent!" );
        
        if( testXml.exists() ) testXml.delete();
    }
}