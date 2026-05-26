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
import java.util.*;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * See the documentation and patterns to be used in this class in the {@link StreamsUtils} factory class.
 *
 * @author José
 */
public class FilteringAllMaxSpliterator<E> implements Spliterator<E> {

    private final Spliterator<E> spliterator;

    private final Comparator<? super E> comparator;

    private Stream.Builder<E> builder = Stream.builder();

    private E currentMax;

    private boolean hasMore = true;

    private boolean maxesBuilt = false;

    private Iterator<E> maxes;

    public static <E> FilteringAllMaxSpliterator<E> of(Spliterator<E> spliterator, Comparator<? super E> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private FilteringAllMaxSpliterator(Spliterator<E> spliterator, Comparator<? super E> comparator) {
        this.spliterator = spliterator;
        this.comparator = comparator;
    }

    @Override
    public boolean tryAdvance(Consumer<? super E> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Spliterator<E> trySplit() {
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

    @Override
    public Comparator<? super E> getComparator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
