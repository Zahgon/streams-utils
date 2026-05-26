/*
 * Copyright (C) 2016 José Paumard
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
import java.util.stream.DoubleStream;

/**
 * See the documentation and patterns to be used in this class in the {@link StreamsUtils} factory class.
 *
 * @author José
 */
public class RollingOfDoubleSpliterator implements Spliterator<DoubleStream> {

    private final int grouping;

    private final OfDouble spliterator;

    private final double[] buffer;

    private final AtomicInteger bufferWriteIndex = new AtomicInteger(0);

    private final AtomicInteger bufferReadIndex = new AtomicInteger(0);

    public static RollingOfDoubleSpliterator of(OfDouble spliterator, int grouping) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private RollingOfDoubleSpliterator(OfDouble spliterator, int grouping) {
        this.spliterator = spliterator;
        this.grouping = grouping;
        this.buffer = new double[grouping + 1];
    }

    @Override
    public boolean tryAdvance(Consumer<? super DoubleStream> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean advanceSpliterator() {
        return spliterator.tryAdvance((double element) -> {
            buffer[bufferWriteIndex.get() % buffer.length] = element;
            bufferWriteIndex.incrementAndGet();
        });
    }

    @Override
    public Spliterator<DoubleStream> trySplit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private DoubleStream buildSubstream() {
        DoubleStream.Builder subBuilder = DoubleStream.builder();
        for (int i = 0; i < grouping; i++) {
            subBuilder.add(buffer[(i + bufferReadIndex.get()) % buffer.length]);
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
