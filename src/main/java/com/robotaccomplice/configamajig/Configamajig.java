/*
 * Copyright 2016 Jonathan Machen <jmachen@robotaccomplice.com>.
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

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.xml.XmlFactory;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import java.io.File;
import java.io.IOException;

/**
 * The interface representing the structure of a concrete implementation of a
 * Configamajig object
 *
 * @author Jonathan Machen {@literal <jon.machen@robotaccomplice.com>}
 */
public interface Configamajig {

    /**
     * An abstract method to facilitate implementation specific configuration
     * validation
     *
     * @return
     * @throws ConfigException
     */
    public boolean isValid() throws ConfigException;

    /**
     * An abstract reference to equals intended to encourage proper, atomic
     * comparison of concrete Configamijig objects
     *
     * @param o the "foreign" object to compare to the current object
     * @return a boolean value representing whether or not the specified object
     * is equal to the current object
     */
    @Override
    public boolean equals(Object o);

    /**
     * An abstract reference to hash intended to encourage proper, atomic
     * comparison of concrete Configamijig objects
     *
     * @return the calculated hashcode as an integer
     */
    @Override
    public int hashCode();

    /**
     * A utility method for pulling version, vendor, and spec title values from
     * the manifest and returning them as a well formatted string for logging or
     * printing purposes
     *
     * @param c The class for which you want to return manifest details
     * @return
     */
    public static String fetchDetailsFromManifest(Class c) {
        Package objectPackage = c.getPackage();

        String name = objectPackage.getSpecificationTitle();
        String vendor = objectPackage.getSpecificationVendor();
        String specVersion = objectPackage.getSpecificationVersion();

        StringBuilder sb = new StringBuilder();

        sb.append("\n=====================================================");
        sb.append("\n MANIFEST DETAILS: ");
        sb.append("\n=====================================================");
        sb.append("\n Package name           : ").append(name);
        sb.append("\n Package vendor         : ").append(vendor);
        sb.append("\n Package version        : ").append(specVersion);
        sb.append("\n=====================================================");

        return sb.toString();
    }

    /**
     * Will pull the configuration file of the specified class based on a file
     * path specified as system property "config.file"
     *
     * @param <T> The concrete class implementing the Configamajig interface
     * @param T The concrete class implementing the Configamajig interface
     * @return A new instance of the specified class (T)
     * @throws com.robotaccomplice.configamajig.ConfigException A Configamajig
     * specific exception
     */
    public static <T extends Configamajig> T fromXmlFile(Class<? extends Configamajig> T)
            throws ConfigException {
        if (System.getProperty("config.file") == null) {
            throw new ConfigException("config.file property not specified!");
        }

        return fromXmlFile(T, System.getProperty("config.file"));
    }

    /**
     * Will pull the configuration file of the specified class based on a file
     * path specified as system property "config.file"
     *
     * @param <T> The concrete class implementing the Configamajig interface
     * @param T The concrete class implementing the Configamajig interface
     * @param filename The name of the existing file which contains a
     * configuration matching the object definition in class T
     * @return A new instance of the specified class (T)
     * @throws com.robotaccomplice.configamajig.ConfigException A Configamajig
     * specific exception
     */
    public static <T extends Configamajig> T fromXmlFile(Class<? extends Configamajig> T, String filename)
            throws ConfigException {
        return fromXmlFile(T, new File(filename));
    }

    /**
     *
     * @param <T>
     * @param T
     * @param file
     * @return
     * @throws ConfigException
     */
    public static <T extends Configamajig> T fromXmlFile(Class<? extends Configamajig> T, File file) throws ConfigException {
        return fromFile(T, file, new XmlMapper(new XmlFactory()));
    }
    
    /**
     * 
     * @param filename
     * @return
     * @throws ConfigException 
     */
    public default File toXmlFile(String filename) throws ConfigException {
        return toFile(filename, new XmlMapper(new XmlFactory()));
    }

   /**
     * Will pull the configuration file of the specified class based on a file
     * path specified as system property "config.file"
     *
     * @param <T> The concrete class implementing the Configamajig interface
     * @param T The concrete class implementing the Configamajig interface
     * @return A new instance of the specified class (T)
     * @throws com.robotaccomplice.configamajig.ConfigException A Configamajig
     * specific exception
     */
    public static <T extends Configamajig> T fromJsonFile(Class<? extends Configamajig> T)
            throws ConfigException {
        if (System.getProperty("config.file") == null) {
            throw new ConfigException("config.file property not specified!");
        }

        return fromJsonFile(T, System.getProperty("config.file"));
    }

    /**
     * 
     * @param <T>
     * @param T
     * @param filename
     * @return
     * @throws ConfigException 
     */
    public static <T extends Configamajig> T fromJsonFile(Class<? extends Configamajig> T, String filename) 
            throws ConfigException {
        return fromJsonFile(T, new File(filename));
    }
    
    /**
     *
     * @param <T>
     * @param T
     * @param file
     * @return
     * @throws ConfigException
     */
    public static <T extends Configamajig> T fromJsonFile(Class<? extends Configamajig> T, File file) throws ConfigException {
        if (file.exists() && file.canRead()) {
            return fromFile(T, file, new ObjectMapper(new JsonFactory()));
        } else {
            throw new ConfigException("Cannot read file : " + file.getAbsolutePath());
        }
    }

    /**
     * 
     * @param filename
     * @return
     * @throws ConfigException 
     */
    public default File toJsonFile(String filename) throws ConfigException {
        return toFile(filename, new ObjectMapper(new JsonFactory()));
    }

    /**
     * Will pull the configuration file of the specified class based on a file
     * path specified as system property "config.file"
     *
     * @param <T> The concrete class implementing the Configamajig interface
     * @param T The concrete class implementing the Configamajig interface
     * @return A new instance of the specified class (T)
     * @throws com.robotaccomplice.configamajig.ConfigException A Configamajig
     * specific exception
     */
    public static <T extends Configamajig> T fromYamlFile(Class<? extends Configamajig> T)
            throws ConfigException {
        if (System.getProperty("config.file") == null) {
            throw new ConfigException("config.file property not specified!");
        }

        return fromYamlFile(T, System.getProperty("config.file"));
    }

    /**
     * 
     * @param <T>
     * @param T
     * @param filename
     * @return
     * @throws ConfigException 
     */
    public static <T extends Configamajig> T fromYamlFile(Class<? extends Configamajig> T, String filename)
            throws ConfigException {
        return fromYamlFile(T, new File(filename));
    }

    /**
     *
     * @param <T>
     * @param T
     * @param file
     * @return
     * @throws ConfigException
     */
    public static <T extends Configamajig> T fromYamlFile(Class<? extends Configamajig> T, File file) throws ConfigException {
        if (file.exists() && file.canRead()) {
            return fromFile(T, file, new ObjectMapper(new YAMLFactory()));
        } else {
            throw new ConfigException("Cannot read file : " + file.getAbsolutePath());
        }
    }

    /**
     * 
     * @param filename
     * @return
     * @throws ConfigException 
     */
    public default File toYamlFile(String filename) throws ConfigException {
        return toFile(filename, new ObjectMapper(new YAMLFactory()));
    }

    /**
     * 
     * @param filename
     * @param mapper
     * @return
     * @throws ConfigException 
     */
    public default File toFile(String filename, ObjectMapper mapper) throws ConfigException {
        try {
            File file = new File(filename);
            mapper.enable(SerializationFeature.INDENT_OUTPUT);
            mapper.writeValue(file, this);
            return file;
        } catch (IOException ioe) {
            throw new ConfigException("Unable to process configuration file: \""
                    + filename + "\" - " + ioe.getMessage(), ioe);
        }
    }
    
    /**
     *
     * @param <T>
     * @param T
     * @param file
     * @param mapper
     * @return
     * @throws ConfigException
     */
    public static <T extends Configamajig> T fromFile(Class<? extends Configamajig> T, File file, ObjectMapper mapper) throws ConfigException {
        String filename = file.getAbsolutePath();
        
        try {
            if (file.exists() && file.canRead()) {
                T config = mapper.readValue(file, (Class<T>)T);
                if (config.isValid()) {
                    return config;
                } else {
                    throw new ConfigException("Configuration file is invalid.");
                }
            } else {
                throw new ConfigException("Cannot read file : " + filename);
            }
        } catch (IOException ioe) {
            throw new ConfigException("Unable to process configuration file: \""
                    + filename + "\" - " + ioe.getMessage(), ioe);
        }
    }
}
