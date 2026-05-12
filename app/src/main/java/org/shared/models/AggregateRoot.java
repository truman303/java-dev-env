package org.shared.models;

/**
 * Base class for aggregate roots.
 * <p>
 * An aggregate root is the entry point to an aggregate -- a cluster of
 * domain objects treated as a single transactional unit. All external
 * access to the aggregate must go through the root.
 *
 * @param <TId> the type of the aggregate root's unique identifier
 */
public abstract class AggregateRoot<TId> extends Entity<TId> {

    protected AggregateRoot(TId id) {
        super(id);
    }

}