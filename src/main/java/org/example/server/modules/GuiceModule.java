package org.example.server.modules;

import com.google.inject.AbstractModule;
import com.google.inject.Scopes;
import org.example.core.locking.AerospikeLockingService;
import org.example.core.locking.LockingService;
import org.example.core.repository.BookingRepository;
import org.example.core.repository.EventRepository;
import org.example.core.repository.SeatRepository;
import org.example.core.repository.impl.BookingRepositoryImpl;
import org.example.core.repository.impl.EventRepositoryImpl;
import org.example.core.repository.impl.SeatRepositoryImpl;
import org.example.core.services.BookingService;
import org.example.core.services.EventsService;
import org.example.core.services.impl.BookingServiceImpl;
import org.example.core.services.impl.EventsServiceImpl;

public class GuiceModule extends AbstractModule {

        @Override
        protected void configure() {
            bind(BookingService.class).to(BookingServiceImpl.class).in(Scopes.SINGLETON);
            bind(EventsService.class).to(EventsServiceImpl.class).in(Scopes.SINGLETON);
            bind(EventRepository.class).to(EventRepositoryImpl.class).in(Scopes.SINGLETON);
            bind(SeatRepository.class).to(SeatRepositoryImpl.class).in(Scopes.SINGLETON);
            bind(BookingRepository.class).to(BookingRepositoryImpl.class).in(Scopes.SINGLETON);
            bind(LockingService.class).to(AerospikeLockingService.class).in(Scopes.SINGLETON);
        }
}
