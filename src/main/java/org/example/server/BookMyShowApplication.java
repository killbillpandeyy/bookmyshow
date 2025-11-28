package org.example.server;

import com.aerospike.client.AerospikeClient;
import com.google.inject.Guice;
import com.google.inject.Injector;
import io.dropwizard.core.Application;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;
import io.dropwizard.db.DataSourceFactory;
import io.dropwizard.db.PooledDataSourceFactory;
import io.dropwizard.hibernate.HibernateBundle;
import org.example.core.configuration.AppConfiguration;
import org.example.core.managed.AerospikeClientManager;
import org.example.core.stored.StoredBooking;
import org.example.core.stored.StoredEvent;
import org.example.core.stored.StoredSeat;
import org.example.server.modules.AerospikeModule;
import org.example.server.modules.ConfigurationModule;
import org.example.server.modules.GuiceModule;
import org.example.server.modules.HibernateModule;
import org.example.server.resources.BookingResource;
import org.example.server.resources.EventsResource;

public class BookMyShowApplication extends Application<AppConfiguration> {

    private HibernateBundle<AppConfiguration> hibernateBundle;

    public static void main(String[] args) throws Exception{
        new BookMyShowApplication().run(args);
    }

    @Override
    public void initialize(Bootstrap<AppConfiguration> bootstrap) {
        // Create and add HibernateBundle
        hibernateBundle = createHibernateBundle();
        bootstrap.addBundle(hibernateBundle);
    }

    @Override
    public void run(AppConfiguration configuration, Environment environment) {
        Injector injector = Guice.createInjector(
                new ConfigurationModule("C:\\Users\\sande\\IdeaProjects\\bookmyshow\\src\\main\\java\\org\\example\\server\\config\\local.yml"),
                new HibernateModule(hibernateBundle),
                new AerospikeModule(configuration.getAerospike()),
                new GuiceModule()
        );

        AppConfiguration appConfig = injector.getInstance(AppConfiguration.class);
        System.out.println("App: " + appConfig.getApplicationName());
        System.out.println("Port: " + appConfig.getServerConfig().getPort());

        environment.jersey().register(injector.getInstance(EventsResource.class));
        environment.jersey().register(injector.getInstance(BookingResource.class));
        environment.lifecycle().manage(new AerospikeClientManager(
                injector.getInstance(AerospikeClient.class)
        ));
    }
    HibernateBundle<AppConfiguration> createHibernateBundle() {
        return new HibernateBundle<AppConfiguration>(
                StoredBooking.class,
                StoredEvent.class,
                StoredSeat.class
                // Add more entity classes here
        ) {
            @Override
            public DataSourceFactory getDataSourceFactory(AppConfiguration configuration) {
                return configuration.getDatabase();
            }
        };
    }
}
