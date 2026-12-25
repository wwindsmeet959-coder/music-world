.class public final LI1/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;
.implements Ljava/io/Flushable;


# static fields
.field public static final t:LN2/l;


# instance fields
.field public final d:Lu3/z;

.field public final e:J

.field public final f:Lu3/z;

.field public final g:Lu3/z;

.field public final h:Lu3/z;

.field public final i:Ljava/util/LinkedHashMap;

.field public final j:LV2/c;

.field public k:J

.field public l:I

.field public m:Lu3/C;

.field public n:Z

.field public o:Z

.field public p:Z

.field public q:Z

.field public r:Z

.field public final s:LI1/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LN2/l;

    const-string v1, "[a-z0-9_-]{1,120}"

    invoke-direct {v0, v1}, LN2/l;-><init>(Ljava/lang/String;)V

    sput-object v0, LI1/h;->t:LN2/l;

    return-void
.end method

.method public constructor <init>(JLX2/d;Lu3/v;Lu3/z;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p5, p0, LI1/h;->d:Lu3/z;

    iput-wide p1, p0, LI1/h;->e:J

    const-wide/16 v0, 0x0

    cmp-long p1, p1, v0

    if-lez p1, :cond_0

    const-string p1, "journal"

    invoke-virtual {p5, p1}, Lu3/z;->e(Ljava/lang/String;)Lu3/z;

    move-result-object p1

    iput-object p1, p0, LI1/h;->f:Lu3/z;

    const-string p1, "journal.tmp"

    invoke-virtual {p5, p1}, Lu3/z;->e(Ljava/lang/String;)Lu3/z;

    move-result-object p1

    iput-object p1, p0, LI1/h;->g:Lu3/z;

    const-string p1, "journal.bkp"

    invoke-virtual {p5, p1}, Lu3/z;->e(Ljava/lang/String;)Lu3/z;

    move-result-object p1

    iput-object p1, p0, LI1/h;->h:Lu3/z;

    new-instance p1, Ljava/util/LinkedHashMap;

    const/4 p2, 0x0

    const/high16 p5, 0x3f400000    # 0.75f

    const/4 v0, 0x1

    invoke-direct {p1, p2, p5, v0}, Ljava/util/LinkedHashMap;-><init>(IFZ)V

    iput-object p1, p0, LI1/h;->i:Ljava/util/LinkedHashMap;

    invoke-static {}, LQ2/y;->b()LQ2/m0;

    move-result-object p1

    const/4 p2, 0x0

    invoke-virtual {p3, v0, p2}, LX2/d;->U(ILjava/lang/String;)LQ2/s;

    move-result-object p2

    invoke-static {p1, p2}, Lf/b;->n(Lu2/g;Lu2/i;)Lu2/i;

    move-result-object p1

    invoke-static {p1}, LQ2/y;->a(Lu2/i;)LV2/c;

    move-result-object p1

    iput-object p1, p0, LI1/h;->j:LV2/c;

    new-instance p1, LI1/f;

    invoke-direct {p1, p4}, LI1/f;-><init>(Lu3/v;)V

    iput-object p1, p0, LI1/h;->s:LI1/f;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "maxSize <= 0"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static C(Ljava/lang/String;)V
    .locals 2

    sget-object v0, LI1/h;->t:LN2/l;

    invoke-virtual {v0, p0}, LN2/l;->d(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "keys must match regex [a-z0-9_-]{1,120}: \""

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p0, 0x22

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final b(LI1/h;LI1/c;Z)V
    .locals 9

    monitor-enter p0

    :try_start_0
    iget-object v0, p1, LI1/c;->b:Ljava/lang/Object;

    check-cast v0, LI1/d;

    iget-object v1, v0, LI1/d;->g:LI1/c;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_e

    const/4 v1, 0x0

    const/4 v2, 0x2

    if-eqz p2, :cond_5

    iget-boolean v3, v0, LI1/d;->f:Z

    if-nez v3, :cond_5

    move v3, v1

    :goto_0
    if-ge v3, v2, :cond_1

    iget-object v4, p1, LI1/c;->c:Ljava/lang/Object;

    check-cast v4, [Z

    aget-boolean v4, v4, v3

    if-eqz v4, :cond_0

    iget-object v4, p0, LI1/h;->s:LI1/f;

    iget-object v5, v0, LI1/d;->d:Ljava/util/ArrayList;

    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lu3/z;

    invoke-virtual {v4, v5}, Lu3/o;->e(Lu3/z;)Z

    move-result v4

    if-nez v4, :cond_0

    invoke-virtual {p1, v1}, LI1/c;->a(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    goto/16 :goto_8

    :catchall_0
    move-exception p1

    goto/16 :goto_9

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    move p1, v1

    :goto_1
    if-ge p1, v2, :cond_6

    :try_start_1
    iget-object v3, v0, LI1/d;->d:Ljava/util/ArrayList;

    invoke-virtual {v3, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lu3/z;

    iget-object v4, v0, LI1/d;->c:Ljava/util/ArrayList;

    invoke-virtual {v4, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lu3/z;

    iget-object v5, p0, LI1/h;->s:LI1/f;

    invoke-virtual {v5, v3}, Lu3/o;->e(Lu3/z;)Z

    move-result v5

    if-eqz v5, :cond_2

    iget-object v5, p0, LI1/h;->s:LI1/f;

    invoke-virtual {v5, v3, v4}, LI1/f;->l(Lu3/z;Lu3/z;)V

    goto :goto_2

    :cond_2
    iget-object v3, p0, LI1/h;->s:LI1/f;

    iget-object v5, v0, LI1/d;->c:Ljava/util/ArrayList;

    invoke-virtual {v5, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lu3/z;

    invoke-virtual {v3, v5}, Lu3/o;->e(Lu3/z;)Z

    move-result v6

    if-nez v6, :cond_3

    invoke-virtual {v3, v5}, LI1/f;->j(Lu3/z;)Lu3/H;

    move-result-object v3

    invoke-static {v3}, LS1/e;->a(Ljava/io/Closeable;)V

    :cond_3
    :goto_2
    iget-object v3, v0, LI1/d;->b:[J

    aget-wide v5, v3, p1

    iget-object v3, p0, LI1/h;->s:LI1/f;

    invoke-virtual {v3, v4}, Lu3/o;->g(Lu3/z;)Lu3/n;

    move-result-object v3

    iget-object v3, v3, Lu3/n;->d:Ljava/lang/Long;

    if-eqz v3, :cond_4

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    goto :goto_3

    :cond_4
    const-wide/16 v3, 0x0

    :goto_3
    iget-object v7, v0, LI1/d;->b:[J

    aput-wide v3, v7, p1

    iget-wide v7, p0, LI1/h;->k:J

    sub-long/2addr v7, v5

    add-long/2addr v7, v3

    iput-wide v7, p0, LI1/h;->k:J

    add-int/lit8 p1, p1, 0x1

    goto :goto_1

    :cond_5
    move p1, v1

    :goto_4
    if-ge p1, v2, :cond_6

    iget-object v3, p0, LI1/h;->s:LI1/f;

    iget-object v4, v0, LI1/d;->d:Ljava/util/ArrayList;

    invoke-virtual {v4, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lu3/z;

    invoke-virtual {v3, v4}, Lu3/o;->d(Lu3/z;)V

    add-int/lit8 p1, p1, 0x1

    goto :goto_4

    :cond_6
    const/4 p1, 0x0

    iput-object p1, v0, LI1/d;->g:LI1/c;

    iget-boolean p1, v0, LI1/d;->f:Z

    if-eqz p1, :cond_7

    invoke-virtual {p0, v0}, LI1/h;->A(LI1/d;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    goto :goto_8

    :cond_7
    :try_start_2
    iget p1, p0, LI1/h;->l:I

    const/4 v2, 0x1

    add-int/2addr p1, v2

    iput p1, p0, LI1/h;->l:I

    iget-object p1, p0, LI1/h;->m:Lu3/C;

    invoke-static {p1}, LE2/l;->b(Ljava/lang/Object;)V

    const/16 v3, 0x20

    const/16 v4, 0xa

    if-nez p2, :cond_9

    iget-boolean p2, v0, LI1/d;->e:Z

    if-eqz p2, :cond_8

    goto :goto_5

    :cond_8
    iget-object p2, p0, LI1/h;->i:Ljava/util/LinkedHashMap;

    iget-object v5, v0, LI1/d;->a:Ljava/lang/String;

    invoke-virtual {p2, v5}, Ljava/util/AbstractMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    const-string p2, "REMOVE"

    invoke-virtual {p1, p2}, Lu3/C;->K(Ljava/lang/String;)Lu3/i;

    invoke-virtual {p1, v3}, Lu3/C;->w(I)Lu3/i;

    iget-object p2, v0, LI1/d;->a:Ljava/lang/String;

    invoke-virtual {p1, p2}, Lu3/C;->K(Ljava/lang/String;)Lu3/i;

    invoke-virtual {p1, v4}, Lu3/C;->w(I)Lu3/i;

    goto :goto_7

    :cond_9
    :goto_5
    iput-boolean v2, v0, LI1/d;->e:Z

    const-string p2, "CLEAN"

    invoke-virtual {p1, p2}, Lu3/C;->K(Ljava/lang/String;)Lu3/i;

    invoke-virtual {p1, v3}, Lu3/C;->w(I)Lu3/i;

    iget-object p2, v0, LI1/d;->a:Ljava/lang/String;

    invoke-virtual {p1, p2}, Lu3/C;->K(Ljava/lang/String;)Lu3/i;

    iget-object p2, v0, LI1/d;->b:[J

    array-length v0, p2

    move v5, v1

    :goto_6
    if-ge v5, v0, :cond_a

    aget-wide v6, p2, v5

    invoke-virtual {p1, v3}, Lu3/C;->w(I)Lu3/i;

    invoke-virtual {p1, v6, v7}, Lu3/C;->c(J)Lu3/i;

    add-int/lit8 v5, v5, 0x1

    goto :goto_6

    :cond_a
    invoke-virtual {p1, v4}, Lu3/C;->w(I)Lu3/i;

    :goto_7
    invoke-virtual {p1}, Lu3/C;->flush()V

    iget-wide p1, p0, LI1/h;->k:J

    iget-wide v3, p0, LI1/h;->e:J

    cmp-long p1, p1, v3

    if-gtz p1, :cond_c

    iget p1, p0, LI1/h;->l:I

    const/16 p2, 0x7d0

    if-lt p1, p2, :cond_b

    move v1, v2

    :cond_b
    if-eqz v1, :cond_d

    :cond_c
    invoke-virtual {p0}, LI1/h;->j()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_d
    monitor-exit p0

    :goto_8
    return-void

    :cond_e
    :try_start_3
    const-string p1, "Check failed."

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    :goto_9
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw p1
.end method


# virtual methods
.method public final A(LI1/d;)V
    .locals 10

    iget v0, p1, LI1/d;->h:I

    const/16 v1, 0xa

    const/16 v2, 0x20

    iget-object v3, p1, LI1/d;->a:Ljava/lang/String;

    if-lez v0, :cond_0

    iget-object v0, p0, LI1/h;->m:Lu3/C;

    if-eqz v0, :cond_0

    const-string v4, "DIRTY"

    invoke-virtual {v0, v4}, Lu3/C;->K(Ljava/lang/String;)Lu3/i;

    invoke-virtual {v0, v2}, Lu3/C;->w(I)Lu3/i;

    invoke-virtual {v0, v3}, Lu3/C;->K(Ljava/lang/String;)Lu3/i;

    invoke-virtual {v0, v1}, Lu3/C;->w(I)Lu3/i;

    invoke-virtual {v0}, Lu3/C;->flush()V

    :cond_0
    iget v0, p1, LI1/d;->h:I

    const/4 v4, 0x1

    if-gtz v0, :cond_5

    iget-object v0, p1, LI1/d;->g:LI1/c;

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_0
    const/4 v5, 0x2

    if-ge v0, v5, :cond_2

    iget-object v5, p1, LI1/d;->c:Ljava/util/ArrayList;

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lu3/z;

    iget-object v6, p0, LI1/h;->s:LI1/f;

    invoke-virtual {v6, v5}, Lu3/o;->d(Lu3/z;)V

    iget-wide v5, p0, LI1/h;->k:J

    iget-object v7, p1, LI1/d;->b:[J

    aget-wide v8, v7, v0

    sub-long/2addr v5, v8

    iput-wide v5, p0, LI1/h;->k:J

    const-wide/16 v5, 0x0

    aput-wide v5, v7, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    iget p1, p0, LI1/h;->l:I

    add-int/2addr p1, v4

    iput p1, p0, LI1/h;->l:I

    iget-object p1, p0, LI1/h;->m:Lu3/C;

    if-eqz p1, :cond_3

    const-string v0, "REMOVE"

    invoke-virtual {p1, v0}, Lu3/C;->K(Ljava/lang/String;)Lu3/i;

    invoke-virtual {p1, v2}, Lu3/C;->w(I)Lu3/i;

    invoke-virtual {p1, v3}, Lu3/C;->K(Ljava/lang/String;)Lu3/i;

    invoke-virtual {p1, v1}, Lu3/C;->w(I)Lu3/i;

    :cond_3
    iget-object p1, p0, LI1/h;->i:Ljava/util/LinkedHashMap;

    invoke-virtual {p1, v3}, Ljava/util/AbstractMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget p1, p0, LI1/h;->l:I

    const/16 v0, 0x7d0

    if-lt p1, v0, :cond_4

    invoke-virtual {p0}, LI1/h;->j()V

    :cond_4
    return-void

    :cond_5
    :goto_1
    iput-boolean v4, p1, LI1/d;->f:Z

    return-void
.end method

.method public final B()V
    .locals 4

    :goto_0
    iget-wide v0, p0, LI1/h;->k:J

    iget-wide v2, p0, LI1/h;->e:J

    cmp-long v0, v0, v2

    if-lez v0, :cond_2

    iget-object v0, p0, LI1/h;->i:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LI1/d;

    iget-boolean v2, v1, LI1/d;->f:Z

    if-nez v2, :cond_0

    invoke-virtual {p0, v1}, LI1/h;->A(LI1/d;)V

    goto :goto_0

    :cond_1
    return-void

    :cond_2
    const/4 v0, 0x0

    iput-boolean v0, p0, LI1/h;->q:Z

    return-void
.end method

.method public final declared-synchronized G()V
    .locals 10

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LI1/h;->m:Lu3/C;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lu3/C;->close()V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_7

    :cond_0
    :goto_0
    iget-object v0, p0, LI1/h;->s:LI1/f;

    iget-object v1, p0, LI1/h;->g:Lu3/z;

    invoke-virtual {v0, v1}, LI1/f;->j(Lu3/z;)Lu3/H;

    move-result-object v0

    invoke-static {v0}, Ld1/r;->c(Lu3/H;)Lu3/C;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v1, 0x0

    :try_start_1
    const-string v2, "libcore.io.DiskLruCache"

    invoke-virtual {v0, v2}, Lu3/C;->K(Ljava/lang/String;)Lu3/i;

    const/16 v2, 0xa

    invoke-virtual {v0, v2}, Lu3/C;->w(I)Lu3/i;

    const-string v3, "1"

    invoke-virtual {v0, v3}, Lu3/C;->K(Ljava/lang/String;)Lu3/i;

    invoke-virtual {v0, v2}, Lu3/C;->w(I)Lu3/i;

    const/4 v3, 0x1

    int-to-long v3, v3

    invoke-virtual {v0, v3, v4}, Lu3/C;->c(J)Lu3/i;

    invoke-virtual {v0, v2}, Lu3/C;->w(I)Lu3/i;

    const/4 v3, 0x2

    int-to-long v3, v3

    invoke-virtual {v0, v3, v4}, Lu3/C;->c(J)Lu3/i;

    invoke-virtual {v0, v2}, Lu3/C;->w(I)Lu3/i;

    invoke-virtual {v0, v2}, Lu3/C;->w(I)Lu3/i;

    iget-object v3, p0, LI1/h;->i:Ljava/util/LinkedHashMap;

    invoke-virtual {v3}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LI1/d;

    iget-object v5, v4, LI1/d;->g:LI1/c;

    const/16 v6, 0x20

    if-eqz v5, :cond_1

    const-string v5, "DIRTY"

    invoke-virtual {v0, v5}, Lu3/C;->K(Ljava/lang/String;)Lu3/i;

    invoke-virtual {v0, v6}, Lu3/C;->w(I)Lu3/i;

    iget-object v4, v4, LI1/d;->a:Ljava/lang/String;

    invoke-virtual {v0, v4}, Lu3/C;->K(Ljava/lang/String;)Lu3/i;

    invoke-virtual {v0, v2}, Lu3/C;->w(I)Lu3/i;

    goto :goto_1

    :catchall_1
    move-exception v2

    goto :goto_3

    :cond_1
    const-string v5, "CLEAN"

    invoke-virtual {v0, v5}, Lu3/C;->K(Ljava/lang/String;)Lu3/i;

    invoke-virtual {v0, v6}, Lu3/C;->w(I)Lu3/i;

    iget-object v5, v4, LI1/d;->a:Ljava/lang/String;

    invoke-virtual {v0, v5}, Lu3/C;->K(Ljava/lang/String;)Lu3/i;

    iget-object v4, v4, LI1/d;->b:[J

    array-length v5, v4

    move v7, v1

    :goto_2
    if-ge v7, v5, :cond_2

    aget-wide v8, v4, v7

    invoke-virtual {v0, v6}, Lu3/C;->w(I)Lu3/i;

    invoke-virtual {v0, v8, v9}, Lu3/C;->c(J)Lu3/i;

    add-int/lit8 v7, v7, 0x1

    goto :goto_2

    :cond_2
    invoke-virtual {v0, v2}, Lu3/C;->w(I)Lu3/i;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :cond_3
    :try_start_2
    invoke-virtual {v0}, Lu3/C;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    const/4 v0, 0x0

    goto :goto_5

    :catchall_2
    move-exception v0

    goto :goto_5

    :goto_3
    :try_start_3
    invoke-virtual {v0}, Lu3/C;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto :goto_4

    :catchall_3
    move-exception v0

    :try_start_4
    invoke-static {v2, v0}, Lq2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :goto_4
    move-object v0, v2

    :goto_5
    if-nez v0, :cond_5

    iget-object v0, p0, LI1/h;->s:LI1/f;

    iget-object v2, p0, LI1/h;->f:Lu3/z;

    invoke-virtual {v0, v2}, Lu3/o;->e(Lu3/z;)Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object v0, p0, LI1/h;->s:LI1/f;

    iget-object v2, p0, LI1/h;->f:Lu3/z;

    iget-object v3, p0, LI1/h;->h:Lu3/z;

    invoke-virtual {v0, v2, v3}, LI1/f;->l(Lu3/z;Lu3/z;)V

    iget-object v0, p0, LI1/h;->s:LI1/f;

    iget-object v2, p0, LI1/h;->g:Lu3/z;

    iget-object v3, p0, LI1/h;->f:Lu3/z;

    invoke-virtual {v0, v2, v3}, LI1/f;->l(Lu3/z;Lu3/z;)V

    iget-object v0, p0, LI1/h;->s:LI1/f;

    iget-object v2, p0, LI1/h;->h:Lu3/z;

    invoke-virtual {v0, v2}, Lu3/o;->d(Lu3/z;)V

    goto :goto_6

    :cond_4
    iget-object v0, p0, LI1/h;->s:LI1/f;

    iget-object v2, p0, LI1/h;->g:Lu3/z;

    iget-object v3, p0, LI1/h;->f:Lu3/z;

    invoke-virtual {v0, v2, v3}, LI1/f;->l(Lu3/z;Lu3/z;)V

    :goto_6
    invoke-virtual {p0}, LI1/h;->k()Lu3/C;

    move-result-object v0

    iput-object v0, p0, LI1/h;->m:Lu3/C;

    iput v1, p0, LI1/h;->l:I

    iput-boolean v1, p0, LI1/h;->n:Z

    iput-boolean v1, p0, LI1/h;->r:Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    monitor-exit p0

    return-void

    :cond_5
    :try_start_5
    throw v0

    :goto_7
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    throw v0
.end method

.method public final declared-synchronized c(Ljava/lang/String;)LI1/c;
    .locals 4

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, LI1/h;->p:Z

    if-nez v0, :cond_7

    invoke-static {p1}, LI1/h;->C(Ljava/lang/String;)V

    invoke-virtual {p0}, LI1/h;->i()V

    iget-object v0, p0, LI1/h;->i:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI1/d;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v2, v0, LI1/d;->g:LI1/c;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :cond_0
    move-object v2, v1

    :goto_0
    if-eqz v2, :cond_1

    monitor-exit p0

    return-object v1

    :cond_1
    if-eqz v0, :cond_2

    :try_start_1
    iget v2, v0, LI1/d;->h:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v2, :cond_2

    monitor-exit p0

    return-object v1

    :cond_2
    :try_start_2
    iget-boolean v2, p0, LI1/h;->q:Z

    if-nez v2, :cond_6

    iget-boolean v2, p0, LI1/h;->r:Z

    if-eqz v2, :cond_3

    goto :goto_2

    :cond_3
    iget-object v2, p0, LI1/h;->m:Lu3/C;

    invoke-static {v2}, LE2/l;->b(Ljava/lang/Object;)V

    const-string v3, "DIRTY"

    invoke-virtual {v2, v3}, Lu3/C;->K(Ljava/lang/String;)Lu3/i;

    const/16 v3, 0x20

    invoke-virtual {v2, v3}, Lu3/C;->w(I)Lu3/i;

    invoke-virtual {v2, p1}, Lu3/C;->K(Ljava/lang/String;)Lu3/i;

    const/16 v3, 0xa

    invoke-virtual {v2, v3}, Lu3/C;->w(I)Lu3/i;

    invoke-virtual {v2}, Lu3/C;->flush()V

    iget-boolean v2, p0, LI1/h;->n:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-eqz v2, :cond_4

    monitor-exit p0

    return-object v1

    :cond_4
    if-nez v0, :cond_5

    :try_start_3
    new-instance v0, LI1/d;

    invoke-direct {v0, p0, p1}, LI1/d;-><init>(LI1/h;Ljava/lang/String;)V

    iget-object v1, p0, LI1/h;->i:Ljava/util/LinkedHashMap;

    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_5
    :goto_1
    new-instance p1, LI1/c;

    invoke-direct {p1, p0, v0}, LI1/c;-><init>(LI1/h;LI1/d;)V

    iput-object p1, v0, LI1/d;->g:LI1/c;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    monitor-exit p0

    return-object p1

    :cond_6
    :goto_2
    :try_start_4
    invoke-virtual {p0}, LI1/h;->j()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    monitor-exit p0

    return-object v1

    :cond_7
    :try_start_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "cache is closed"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :goto_3
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    throw p1
.end method

.method public final declared-synchronized close()V
    .locals 7

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, LI1/h;->o:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_3

    iget-boolean v0, p0, LI1/h;->p:Z

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, p0, LI1/h;->i:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v0

    const/4 v2, 0x0

    new-array v3, v2, [LI1/d;

    invoke-interface {v0, v3}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LI1/d;

    array-length v3, v0

    :goto_0
    if-ge v2, v3, :cond_2

    aget-object v4, v0, v2

    iget-object v4, v4, LI1/d;->g:LI1/c;

    if-eqz v4, :cond_1

    iget-object v5, v4, LI1/c;->b:Ljava/lang/Object;

    check-cast v5, LI1/d;

    iget-object v6, v5, LI1/d;->g:LI1/c;

    invoke-static {v6, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    iput-boolean v1, v5, LI1/d;->f:Z

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_2
    invoke-virtual {p0}, LI1/h;->B()V

    iget-object v0, p0, LI1/h;->j:LV2/c;

    const/4 v2, 0x0

    invoke-static {v0, v2}, LQ2/y;->c(LQ2/w;Ljava/util/concurrent/CancellationException;)V

    iget-object v0, p0, LI1/h;->m:Lu3/C;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lu3/C;->close()V

    iput-object v2, p0, LI1/h;->m:Lu3/C;

    iput-boolean v1, p0, LI1/h;->p:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_3
    :goto_1
    :try_start_1
    iput-boolean v1, p0, LI1/h;->p:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :goto_2
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0
.end method

.method public final declared-synchronized f(Ljava/lang/String;)LI1/e;
    .locals 4

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, LI1/h;->p:Z

    if-nez v0, :cond_4

    invoke-static {p1}, LI1/h;->C(Ljava/lang/String;)V

    invoke-virtual {p0}, LI1/h;->i()V

    iget-object v0, p0, LI1/h;->i:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI1/d;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, LI1/d;->a()LI1/e;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_2

    :cond_0
    iget v1, p0, LI1/h;->l:I

    const/4 v2, 0x1

    add-int/2addr v1, v2

    iput v1, p0, LI1/h;->l:I

    iget-object v1, p0, LI1/h;->m:Lu3/C;

    invoke-static {v1}, LE2/l;->b(Ljava/lang/Object;)V

    const-string v3, "READ"

    invoke-virtual {v1, v3}, Lu3/C;->K(Ljava/lang/String;)Lu3/i;

    const/16 v3, 0x20

    invoke-virtual {v1, v3}, Lu3/C;->w(I)Lu3/i;

    invoke-virtual {v1, p1}, Lu3/C;->K(Ljava/lang/String;)Lu3/i;

    const/16 p1, 0xa

    invoke-virtual {v1, p1}, Lu3/C;->w(I)Lu3/i;

    iget p1, p0, LI1/h;->l:I

    const/16 v1, 0x7d0

    if-lt p1, v1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    if-eqz v2, :cond_2

    invoke-virtual {p0}, LI1/h;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_2
    :goto_1
    monitor-exit p0

    return-object v0

    :cond_3
    :goto_2
    monitor-exit p0

    const/4 p1, 0x0

    return-object p1

    :cond_4
    :try_start_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "cache is closed"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :goto_3
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final declared-synchronized flush()V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, LI1/h;->o:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    iget-boolean v0, p0, LI1/h;->p:Z

    if-nez v0, :cond_1

    invoke-virtual {p0}, LI1/h;->B()V

    iget-object v0, p0, LI1/h;->m:Lu3/C;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lu3/C;->flush()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    goto :goto_0

    :cond_1
    :try_start_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "cache is closed"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :goto_0
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0
.end method

.method public final declared-synchronized i()V
    .locals 4

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, LI1/h;->o:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    iget-object v0, p0, LI1/h;->s:LI1/f;

    iget-object v1, p0, LI1/h;->g:Lu3/z;

    invoke-virtual {v0, v1}, Lu3/o;->d(Lu3/z;)V

    iget-object v0, p0, LI1/h;->s:LI1/f;

    iget-object v1, p0, LI1/h;->h:Lu3/z;

    invoke-virtual {v0, v1}, Lu3/o;->e(Lu3/z;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LI1/h;->s:LI1/f;

    iget-object v1, p0, LI1/h;->f:Lu3/z;

    invoke-virtual {v0, v1}, Lu3/o;->e(Lu3/z;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LI1/h;->s:LI1/f;

    iget-object v1, p0, LI1/h;->h:Lu3/z;

    invoke-virtual {v0, v1}, Lu3/o;->d(Lu3/z;)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_1
    iget-object v0, p0, LI1/h;->s:LI1/f;

    iget-object v1, p0, LI1/h;->h:Lu3/z;

    iget-object v2, p0, LI1/h;->f:Lu3/z;

    invoke-virtual {v0, v1, v2}, LI1/f;->l(Lu3/z;Lu3/z;)V

    :cond_2
    :goto_0
    iget-object v0, p0, LI1/h;->s:LI1/f;

    iget-object v1, p0, LI1/h;->f:Lu3/z;

    invoke-virtual {v0, v1}, Lu3/o;->e(Lu3/z;)Z

    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const/4 v1, 0x1

    if-eqz v0, :cond_3

    :try_start_2
    invoke-virtual {p0}, LI1/h;->u()V

    invoke-virtual {p0}, LI1/h;->n()V

    iput-boolean v1, p0, LI1/h;->o:Z
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-void

    :catch_0
    const/4 v0, 0x0

    :try_start_3
    invoke-virtual {p0}, LI1/h;->close()V

    iget-object v2, p0, LI1/h;->s:LI1/f;

    iget-object v3, p0, LI1/h;->d:Lu3/z;

    invoke-static {v2, v3}, Landroid/support/v4/media/session/b;->F(Lu3/o;Lu3/z;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    iput-boolean v0, p0, LI1/h;->p:Z

    goto :goto_1

    :catchall_1
    move-exception v1

    iput-boolean v0, p0, LI1/h;->p:Z

    throw v1

    :cond_3
    :goto_1
    invoke-virtual {p0}, LI1/h;->G()V

    iput-boolean v1, p0, LI1/h;->o:Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    monitor-exit p0

    return-void

    :goto_2
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    throw v0
.end method

.method public final j()V
    .locals 4

    new-instance v0, LI1/g;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LI1/g;-><init>(LI1/h;Lu2/d;)V

    const/4 v2, 0x3

    iget-object v3, p0, LI1/h;->j:LV2/c;

    invoke-static {v3, v1, v1, v0, v2}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    return-void
.end method

.method public final k()Lu3/C;
    .locals 4

    const/4 v0, 0x1

    const-string v1, "file"

    iget-object v2, p0, LI1/h;->s:LI1/f;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v3, p0, LI1/h;->f:Lu3/z;

    invoke-static {v1, v3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1, v3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v1, v2, LI1/f;->b:Lu3/v;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3}, Lu3/z;->f()Ljava/io/File;

    move-result-object v1

    sget-object v2, Lu3/x;->a:Ljava/util/logging/Logger;

    new-instance v2, Ljava/io/FileOutputStream;

    invoke-direct {v2, v1, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;Z)V

    new-instance v1, Lu3/c;

    new-instance v3, Lu3/L;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-direct {v1, v2, v3, v0}, Lu3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    new-instance v0, LI1/i;

    new-instance v2, LI1/b;

    const/4 v3, 0x0

    invoke-direct {v2, v3, p0}, LI1/b;-><init>(ILjava/lang/Object;)V

    invoke-direct {v0, v1, v2}, LI1/i;-><init>(Lu3/H;LI1/b;)V

    invoke-static {v0}, Ld1/r;->c(Lu3/H;)Lu3/C;

    move-result-object v0

    return-object v0
.end method

.method public final n()V
    .locals 9

    iget-object v0, p0, LI1/h;->i:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const-wide/16 v1, 0x0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LI1/d;

    iget-object v4, v3, LI1/d;->g:LI1/c;

    const/4 v5, 0x2

    const/4 v6, 0x0

    if-nez v4, :cond_1

    :goto_1
    if-ge v6, v5, :cond_0

    iget-object v4, v3, LI1/d;->b:[J

    aget-wide v7, v4, v6

    add-long/2addr v1, v7

    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_1
    const/4 v4, 0x0

    iput-object v4, v3, LI1/d;->g:LI1/c;

    :goto_2
    if-ge v6, v5, :cond_2

    iget-object v4, v3, LI1/d;->c:Ljava/util/ArrayList;

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lu3/z;

    iget-object v7, p0, LI1/h;->s:LI1/f;

    invoke-virtual {v7, v4}, Lu3/o;->d(Lu3/z;)V

    iget-object v4, v3, LI1/d;->d:Ljava/util/ArrayList;

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lu3/z;

    invoke-virtual {v7, v4}, Lu3/o;->d(Lu3/z;)V

    add-int/lit8 v6, v6, 0x1

    goto :goto_2

    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    :cond_3
    iput-wide v1, p0, LI1/h;->k:J

    return-void
.end method

.method public final u()V
    .locals 11

    const-string v0, ", "

    const-string v1, "unexpected journal header: ["

    iget-object v2, p0, LI1/h;->s:LI1/f;

    iget-object v3, p0, LI1/h;->f:Lu3/z;

    invoke-virtual {v2, v3}, LI1/f;->k(Lu3/z;)Lu3/J;

    move-result-object v2

    invoke-static {v2}, Ld1/r;->d(Lu3/J;)Lu3/D;

    move-result-object v2

    const-wide v3, 0x7fffffffffffffffL

    :try_start_0
    invoke-virtual {v2, v3, v4}, Lu3/D;->B(J)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v3, v4}, Lu3/D;->B(J)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2, v3, v4}, Lu3/D;->B(J)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v2, v3, v4}, Lu3/D;->B(J)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v2, v3, v4}, Lu3/D;->B(J)Ljava/lang/String;

    move-result-object v9

    const-string v10, "libcore.io.DiskLruCache"

    invoke-virtual {v10, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_1

    const-string v10, "1"

    invoke-virtual {v10, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_1

    const/4 v10, 0x1

    invoke-static {v10}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_1

    const/4 v10, 0x2

    invoke-static {v10}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_1

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-gtz v10, :cond_1

    const/4 v0, 0x0

    :goto_0
    :try_start_1
    invoke-virtual {v2, v3, v4}, Lu3/D;->B(J)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, LI1/h;->z(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/io/EOFException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_2

    :catch_0
    :try_start_2
    iget-object v1, p0, LI1/h;->i:Ljava/util/LinkedHashMap;

    invoke-virtual {v1}, Ljava/util/AbstractMap;->size()I

    move-result v1

    sub-int/2addr v0, v1

    iput v0, p0, LI1/h;->l:I

    invoke-virtual {v2}, Lu3/D;->b()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, LI1/h;->G()V

    goto :goto_1

    :cond_0
    invoke-virtual {p0}, LI1/h;->k()Lu3/C;

    move-result-object v0

    iput-object v0, p0, LI1/h;->m:Lu3/C;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_1
    :try_start_3
    invoke-virtual {v2}, Lu3/D;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    const/4 v0, 0x0

    goto :goto_3

    :catchall_1
    move-exception v0

    goto :goto_3

    :cond_1
    :try_start_4
    new-instance v3, Ljava/io/IOException;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v0, 0x5d

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v3, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_2
    :try_start_5
    invoke-virtual {v2}, Lu3/D;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    goto :goto_3

    :catchall_2
    move-exception v1

    invoke-static {v0, v1}, Lq2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :goto_3
    if-nez v0, :cond_2

    return-void

    :cond_2
    throw v0
.end method

.method public final z(Ljava/lang/String;)V
    .locals 12

    const/4 v0, 0x1

    const/16 v1, 0x20

    const/4 v2, 0x0

    const/4 v3, 0x6

    invoke-static {p1, v1, v2, v2, v3}, LN2/o;->D0(Ljava/lang/CharSequence;CIZI)I

    move-result v4

    const-string v5, "unexpected journal line: "

    const/4 v6, -0x1

    if-eq v4, v6, :cond_8

    add-int/lit8 v7, v4, 0x1

    const/4 v8, 0x4

    invoke-static {p1, v1, v7, v2, v8}, LN2/o;->D0(Ljava/lang/CharSequence;CIZI)I

    move-result v9

    iget-object v10, p0, LI1/h;->i:Ljava/util/LinkedHashMap;

    const-string v11, "substring(...)"

    if-ne v9, v6, :cond_0

    invoke-virtual {p1, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v7

    invoke-static {v11, v7}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    if-ne v4, v3, :cond_1

    const-string v3, "REMOVE"

    invoke-static {p1, v2, v3}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-virtual {v10, v7}, Ljava/util/AbstractMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_0
    invoke-virtual {p1, v7, v9}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v7

    invoke-static {v11, v7}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_1
    invoke-virtual {v10, v7}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_2

    new-instance v3, LI1/d;

    invoke-direct {v3, p0, v7}, LI1/d;-><init>(LI1/h;Ljava/lang/String;)V

    invoke-interface {v10, v7, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    check-cast v3, LI1/d;

    const/4 v7, 0x5

    if-eq v9, v6, :cond_4

    if-ne v4, v7, :cond_4

    const-string v10, "CLEAN"

    invoke-static {p1, v2, v10}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_4

    add-int/2addr v9, v0

    invoke-virtual {p1, v9}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {v11, p1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-array v4, v0, [C

    aput-char v1, v4, v2

    invoke-static {p1, v4}, LN2/o;->S0(Ljava/lang/String;[C)Ljava/util/List;

    move-result-object p1

    iput-boolean v0, v3, LI1/d;->e:Z

    const/4 v1, 0x0

    iput-object v1, v3, LI1/d;->g:LI1/c;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    iget-object v4, v3, LI1/d;->i:LI1/h;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v4, 0x2

    if-ne v1, v4, :cond_3

    :try_start_0
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result v1

    :goto_0
    if-ge v2, v1, :cond_6

    iget-object v4, v3, LI1/d;->b:[J

    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-static {v6}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v6

    aput-wide v6, v4, v2
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    add-int/2addr v2, v0

    goto :goto_0

    :catch_0
    new-instance v0, Ljava/io/IOException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    new-instance v0, Ljava/io/IOException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    if-ne v9, v6, :cond_5

    if-ne v4, v7, :cond_5

    const-string v0, "DIRTY"

    invoke-static {p1, v2, v0}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_5

    new-instance p1, LI1/c;

    invoke-direct {p1, p0, v3}, LI1/c;-><init>(LI1/h;LI1/d;)V

    iput-object p1, v3, LI1/d;->g:LI1/c;

    goto :goto_1

    :cond_5
    if-ne v9, v6, :cond_7

    if-ne v4, v8, :cond_7

    const-string v0, "READ"

    invoke-static {p1, v2, v0}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_7

    :cond_6
    :goto_1
    return-void

    :cond_7
    new-instance v0, Ljava/io/IOException;

    invoke-virtual {v5, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_8
    new-instance v0, Ljava/io/IOException;

    invoke-virtual {v5, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
