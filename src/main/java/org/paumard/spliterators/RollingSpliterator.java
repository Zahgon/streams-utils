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
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.stream.Stream;

/**
 * See the documentation and patterns to be used in this class in the {@link StreamsUtils} factory class.
 *
 * @author José
 */
public class RollingSpliterator<E> implements Spliterator<Stream<E>> {

    private final int grouping;

    private final Spliterator<E> spliterator;

    // we cant create arrays of E
    private final Object[] buffer;

    private final AtomicInteger bufferWriteIndex = new AtomicInteger(0);

    private final AtomicInteger bufferReadIndex = new AtomicInteger(0);

    private boolean lastBufferSent = false;

    public static <E> RollingSpliterator<E> of(Spliterator<E> spliterator, int grouping) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private RollingSpliterator(Spliterator<E> spliterator, int grouping) {
        this.spliterator = spliterator;
        this.grouping = grouping;
        this.buffer = new Object[grouping + 1];
    }

    @Override
    public boolean tryAdvance(Consumer<? super Stream<E>> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean advance(Spliterator<E> spliterator) {
        return spliterator.tryAdvance(element -> {
            buffer[bufferWriteIndex.get() % buffer.length] = element;
            bufferWriteIndex.incrementAndGet();
        });
    }

    @Override
    public Spliterator<Stream<E>> trySplit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    private Stream<E> buildSubstream() {
        Stream.Builder<E> subBuilder = Stream.builder();
        for (int i = 0; i < grouping; i++) {
            subBuilder.add((E) buffer[(i + bufferReadIndex.get()) % buffer.length]);
        }
        bufferReadIndex.incrementAndGet();
        return subBuilder.build();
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
