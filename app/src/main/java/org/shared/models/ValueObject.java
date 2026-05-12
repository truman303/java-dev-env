package org.shared.models;

import java.util.List;
import java.util.Objects;

/**
 * Base class for value objects -- objects defined entirely by their
 * attributes rather than by a unique identity.
 * <p>
 * Two value objects are equal when all of their equality components
 * match. Subclasses must implement {@link #getEqualityComponents()}
 * to declare which fields participate in equality and hashing.
 *
 * <pre>{@code
 * public class Money extends ValueObject {
 *     private final BigDecimal amount;
 *     private final String currency;
 *
 *     @Override
 *     protected List<Object> getEqualityComponents() {
 *         return List.of(amount, currency);
 *     }
 * }
 * }</pre>
 */
public abstract class ValueObject {

    /**
     * Returns the fields that define this value object's identity.
     * The order and contents of the returned list drive both
     * {@link #equals(Object)} and {@link #hashCode()}.
     *
     * @return an ordered list of the equality-defining components
     */
    protected abstract List<Object> getEqualityComponents();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        ValueObject other = (ValueObject) obj;
        return getEqualityComponents().equals(other.getEqualityComponents());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getEqualityComponents().toArray());
    }

}
