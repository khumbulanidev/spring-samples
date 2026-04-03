package com.khumbu.spring.samples.spring.samples.components;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.stereotype.Component;

/***
 * Once bean definitions are created in the context
 * BeanFactoryPostProcessor is called to peform operations before the bean instances are created
 */
@Component
public class CustomBeanPostProcessor implements BeanFactoryPostProcessor {

    private Logger LOGGER = LoggerFactory.getLogger(CustomBeanPostProcessor.class);
    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) throws BeansException {
        LOGGER.info("CustomBeanPostProcessor   post processing beans: " + beanFactory.toString());
    }
}
