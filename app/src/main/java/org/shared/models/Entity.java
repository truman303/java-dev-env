package org.shared.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Base class for domain entities identified by a typed identity.
 * <p>
 * Equality is based solely on the entity's {@code id}, not on its field
 * values. Two entities of the same concrete type with the same id are
 * considered equal, regardless of other state.
 *
 * @param <TId> the type of the entity's unique identifier (must not be null)
 */
public abstract class Entity<TId> implements IHasDomainEvents {

    private final TId id;
    private final List<IDomainEvent> domainEvents;

    /**
     * @param id the unique identifier for this entity; must not be {@code null}
     * @throws NullPointerException if {@code id} is {@code null}
     */
    protected Entity(TId id) {
        Objects.requireNonNull(id, "Entity id cannot be null");
        this.id = id;
        domainEvents = new ArrayList<IDomainEvent>();
    }

    /** Registers a domain event to be dispatched after the unit of work commits. */
    public void addDomainEvent(IDomainEvent domainEvent) {
        domainEvents.add(domainEvent);
    }

    public TId getId() {
        return id;
    }

    /** {@inheritDoc} */
    public List<IDomainEvent> getDomainEvents() {
        return Collections.unmodifiableList(domainEvents);
    }

    /** {@inheritDoc} */
    public void clearDomainEvents() {
        domainEvents.clear();
    }

    /**
     * Identity-based equality: returns {@code true} only when {@code obj} is
     * the exact same entity type and carries the same {@code id}.
     */
    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != this.getClass()) {
            return false;
        }

        Entity<?> other = (Entity<?>) obj;
        return Objects.equals(this.id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.id);
    }

}