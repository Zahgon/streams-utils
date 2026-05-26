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
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;

/**
 * See the documentation and patterns to be used in this class in the {@link StreamsUtils} factory class.
 *
 * @author José
 */
public class GroupingOnSplittingSpliterator<E> implements Spliterator<Stream<E>> {

    private final Spliterator<E> spliterator;

    private final Predicate<? super E> splitter;

    private final boolean included;

    private Stream.Builder<E> currentBuidler = Stream.builder();

    private Stream.Builder<E> nextBuilder = Stream.builder();

    private boolean gateOpen = false;

    private boolean groupReady = false;

    private boolean builderReady = true;

    private boolean hasMore = true;

    public static <E> GroupingOnSplittingSpliterator<E> of(Spliterator<E> spliterator, Predicate<? super E> splitter, boolean included) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private GroupingOnSplittingSpliterator(Spliterator<E> spliterator, Predicate<? super E> splitter, boolean included) {
        this.spliterator = spliterator;
        this.splitter = splitter;
        this.included = included;
    }

    @Override
    public boolean tryAdvance(Consumer<? super Stream<E>> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Spliterator<Stream<E>> trySplit() {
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
