/*
 * Copyright (C) 2015 José Paumard
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.paumard.spliterators;

import org.paumard.streams.StreamsUtils;
import java.util.Objects;
import java.util.Spliterator;
import java.util.function.*;

/**
 * See the documentation and patterns to be used in this class in the {@link StreamsUtils} factory class.
 *
 * @author José
 */
public class ZippingSpliterator<E1, E2, R> implements Spliterator<R> {

    private final Spliterator<E1> spliterator1;

    private final Spliterator<E2> spliterator2;

    private final BiFunction<? super E1, ? super E2, ? extends R> zipper;

    public static class Builder<E1, E2, R> {

        private Spliterator<E1> spliterator1;

        private Spliterator<E2> spliterator2;

        private BiFunction<? super E1, ? super E2, ? extends R> zipper;

        public Builder() {
        }

        public Builder<E1, E2, R> with(Spliterator<E1> spliterator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<E1, E2, R> and(Spliterator<E2> spliterator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<E1, E2, R> mergedBy(BiFunction<? super E1, ? super E2, ? extends R> zipper) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ZippingSpliterator<E1, E2, R> build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    ZippingSpliterator(Spliterator<E1> spliterator1, Spliterator<E2> spliterator2, BiFunction<? super E1, ? super E2, ? extends R> zipper) {
        this.spliterator1 = Objects.requireNonNull(spliterator1, "spliterator1");
        this.spliterator2 = Objects.requireNonNull(spliterator2, "spliterator2");
        this.zipper = Objects.requireNonNull(zipper, "zipper");
    }

    private static class Wrapper<E> {

        private E e;

        public E get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void set(E e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static <E> Wrapper<E> empty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Override
    public boolean tryAdvance(Consumer<? super R> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Spliterator<R> trySplit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long estimateSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int characteristics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
