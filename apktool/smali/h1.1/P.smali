.class public final Lh1/P;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh1/h;


# instance fields
.field public final a:Lj1/f;

.field public final b:LI0/E;

.field public final c:LQ2/w;

.field public final d:LT2/z;

.field public final e:LA/G;

.field public final f:LT2/b;

.field public final g:LG1/q;

.field public final h:Lh1/m;

.field public final i:Lq2/n;

.field public final j:Lq2/n;

.field public final k:Lh1/m;


# direct methods
.method public constructor <init>(Lj1/f;Ljava/util/List;LI0/E;LQ2/w;)V
    .locals 11

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh1/P;->a:Lj1/f;

    iput-object p3, p0, Lh1/P;->b:LI0/E;

    iput-object p4, p0, Lh1/P;->c:LQ2/w;

    new-instance p1, Lh1/J;

    const/4 p3, 0x0

    invoke-direct {p1, p0, p3}, Lh1/J;-><init>(Lh1/P;Lu2/d;)V

    new-instance v2, LA/G;

    invoke-direct {v2, p1}, LA/G;-><init>(LD2/e;)V

    sget p1, LO2/a;->g:I

    new-instance v4, LT2/N;

    const-wide/16 v5, 0x0

    long-to-int p1, v5

    and-int/2addr p1, v1

    if-ne p1, v1, :cond_0

    invoke-static {v5, v6}, LO2/a;->d(J)Z

    move-result v3

    if-nez v3, :cond_0

    move-wide v7, v5

    goto :goto_0

    :cond_0
    sget-object v3, LO2/c;->f:LO2/c;

    invoke-static {v5, v6, v3}, LO2/a;->f(JLO2/c;)J

    move-result-wide v7

    :goto_0
    if-ne p1, v1, :cond_1

    invoke-static {v5, v6}, LO2/a;->d(J)Z

    move-result p1

    if-nez p1, :cond_1

    goto :goto_1

    :cond_1
    sget-object p1, LO2/c;->f:LO2/c;

    invoke-static {v5, v6, p1}, LO2/a;->f(JLO2/c;)J

    move-result-wide v5

    :goto_1
    invoke-direct {v4, v7, v8, v5, v6}, LT2/N;-><init>(JJ)V

    invoke-static {v2, v0}, LT2/F;->f(LA/G;I)LT2/I;

    move-result-object p1

    iget v2, p1, LT2/I;->a:I

    iget-object v3, p1, LT2/I;->c:Ljava/lang/Object;

    check-cast v3, LS2/a;

    invoke-static {v0, v2, v3}, LT2/F;->a(IILS2/a;)LT2/E;

    move-result-object v2

    sget-object v7, LT2/F;->a:LV2/u;

    iget-object v3, p1, LT2/I;->b:Ljava/lang/Object;

    move-object v5, v3

    check-cast v5, LT2/f;

    sget-object v3, LT2/J;->a:LT2/K;

    invoke-virtual {v4, v3}, LT2/N;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    sget-object v3, LQ2/x;->d:LQ2/x;

    :goto_2
    move-object v9, v3

    goto :goto_3

    :cond_2
    sget-object v3, LQ2/x;->g:LQ2/x;

    goto :goto_2

    :goto_3
    new-instance v10, LT2/w;

    const/4 v8, 0x0

    move-object v3, v10

    move-object v6, v2

    invoke-direct/range {v3 .. v8}, LT2/w;-><init>(LT2/N;LT2/f;LT2/x;Ljava/lang/Object;Lu2/d;)V

    iget-object p1, p1, LT2/I;->d:Ljava/lang/Object;

    check-cast p1, Lu2/i;

    invoke-static {p4, p1}, LQ2/y;->r(LQ2/w;Lu2/i;)Lu2/i;

    move-result-object p1

    sget-object v3, LQ2/x;->e:LQ2/x;

    if-ne v9, v3, :cond_3

    new-instance v3, LQ2/g0;

    invoke-direct {v3, p1, v10}, LQ2/g0;-><init>(Lu2/i;LD2/e;)V

    goto :goto_4

    :cond_3
    new-instance v3, LQ2/B;

    invoke-direct {v3, p1, v1, v1}, LQ2/B;-><init>(Lu2/i;ZI)V

    :goto_4
    invoke-virtual {v3, v9, v3, v10}, LQ2/a;->e0(LQ2/x;LQ2/a;LD2/e;)V

    new-instance p1, LT2/z;

    invoke-direct {p1, v2}, LT2/z;-><init>(LT2/E;)V

    iput-object p1, p0, Lh1/P;->d:LT2/z;

    new-instance p1, Lh1/y;

    invoke-direct {p1, p0, p3}, Lh1/y;-><init>(Lh1/P;Lu2/d;)V

    new-instance v2, LA/G;

    invoke-direct {v2, p1}, LA/G;-><init>(LD2/e;)V

    iput-object v2, p0, Lh1/P;->e:LA/G;

    new-instance p1, Lh1/s;

    invoke-direct {p1, p0, p3}, Lh1/s;-><init>(Lh1/P;Lu2/d;)V

    new-instance v2, LT2/b;

    sget-object v3, Lu2/j;->d:Lu2/j;

    sget-object v4, LS2/a;->d:LS2/a;

    const/4 v5, -0x2

    invoke-direct {v2, p1, v3, v5, v4}, LT2/b;-><init>(Lh1/s;Lu2/i;ILS2/a;)V

    iput-object v2, p0, Lh1/P;->f:LT2/b;

    new-instance p1, LG1/q;

    invoke-direct {p1}, LG1/q;-><init>()V

    iput-object p1, p0, Lh1/P;->g:LG1/q;

    new-instance p1, Lh1/m;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p0, p1, Lh1/m;->g:Ljava/lang/Object;

    invoke-static {}, LY2/d;->a()LY2/c;

    move-result-object v2

    iput-object v2, p1, Lh1/m;->d:Ljava/lang/Object;

    new-instance v2, LQ2/n;

    invoke-direct {v2, v1}, LQ2/f0;-><init>(Z)V

    invoke-virtual {v2, p3}, LQ2/f0;->N(LQ2/X;)V

    iput-object v2, p1, Lh1/m;->e:Ljava/lang/Object;

    invoke-static {p2}, Lr2/l;->Y(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p2

    iput-object p2, p1, Lh1/m;->f:Ljava/lang/Object;

    iput-object p1, p0, Lh1/P;->h:Lh1/m;

    new-instance p1, Lh1/n;

    invoke-direct {p1, p0, v1}, Lh1/n;-><init>(Lh1/P;I)V

    invoke-static {p1}, Lq2/a;->d(LD2/a;)Lq2/n;

    move-result-object p1

    iput-object p1, p0, Lh1/P;->i:Lq2/n;

    new-instance p1, Lh1/n;

    invoke-direct {p1, p0, v0}, Lh1/n;-><init>(Lh1/P;I)V

    invoke-static {p1}, Lq2/a;->d(LD2/a;)Lq2/n;

    move-result-object p1

    iput-object p1, p0, Lh1/P;->j:Lq2/n;

    new-instance p1, Lh1/m;

    new-instance p2, LA/J;

    const/16 v0, 0xf

    invoke-direct {p2, v0, p0}, LA/J;-><init>(ILjava/lang/Object;)V

    new-instance v0, Lh1/M;

    invoke-direct {v0, p0, p3}, Lh1/M;-><init>(Lh1/P;Lu2/d;)V

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p4, p1, Lh1/m;->d:Ljava/lang/Object;

    iput-object v0, p1, Lh1/m;->e:Ljava/lang/Object;

    const/4 v0, 0x6

    const v1, 0x7fffffff

    invoke-static {v1, v0, p3}, LS2/l;->a(IILS2/a;)LS2/e;

    move-result-object p3

    iput-object p3, p1, Lh1/m;->f:Ljava/lang/Object;

    new-instance p3, LA/G;

    const/16 v0, 0x1b

    invoke-direct {p3, v0}, LA/G;-><init>(I)V

    iput-object p3, p1, Lh1/m;->g:Ljava/lang/Object;

    invoke-interface {p4}, LQ2/w;->n()Lu2/i;

    move-result-object p3

    sget-object p4, LQ2/t;->e:LQ2/t;

    invoke-interface {p3, p4}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object p3

    check-cast p3, LQ2/X;

    if-eqz p3, :cond_4

    new-instance p4, LA/w;

    const/16 v0, 0x10

    invoke-direct {p4, p2, p1, v0}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-interface {p3, p4}, LQ2/X;->i(LD2/c;)LQ2/G;

    :cond_4
    iput-object p1, p0, Lh1/P;->k:Lh1/m;

    return-void
.end method

.method public static final c(Lh1/P;Lh1/S;Lw2/c;)Ljava/lang/Object;
    .locals 9

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, p2, Lh1/u;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lh1/u;

    iget v1, v0, Lh1/u;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lh1/u;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Lh1/u;

    invoke-direct {v0, p0, p2}, Lh1/u;-><init>(Lh1/P;Lw2/c;)V

    :goto_0
    iget-object p2, v0, Lh1/u;->g:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lh1/u;->i:I

    const/4 v3, 0x0

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v2, :cond_4

    if-eq v2, v6, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p0, v0, Lh1/u;->d:Ljava/lang/Object;

    check-cast p0, LQ2/m;

    :goto_1
    :try_start_0
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_7

    :catchall_0
    move-exception p1

    goto/16 :goto_6

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object p0, v0, Lh1/u;->f:LQ2/n;

    iget-object p1, v0, Lh1/u;->e:Lh1/P;

    iget-object v2, v0, Lh1/u;->d:Ljava/lang/Object;

    check-cast v2, Lh1/S;

    :try_start_1
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-object p2, p0

    move-object p0, p1

    move-object p1, v2

    goto :goto_5

    :cond_3
    iget-object p0, v0, Lh1/u;->d:Ljava/lang/Object;

    check-cast p0, LQ2/m;

    goto :goto_1

    :cond_4
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p2, p1, Lh1/S;->b:LQ2/n;

    :try_start_2
    iget-object v2, p0, Lh1/P;->g:LG1/q;

    invoke-virtual {v2}, LG1/q;->a()Lh1/a0;

    move-result-object v2

    instance-of v7, v2, Lh1/c;

    if-eqz v7, :cond_6

    iget-object v2, p1, Lh1/S;->a:Lw2/i;

    iget-object p1, p1, Lh1/S;->d:Lu2/i;

    iput-object p2, v0, Lh1/u;->d:Ljava/lang/Object;

    iput v6, v0, Lh1/u;->i:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :try_start_3
    invoke-virtual {p0}, Lh1/P;->f()Lh1/Z;

    move-result-object v4

    new-instance v5, Lh1/I;

    invoke-direct {v5, p0, p1, v2, v3}, Lh1/I;-><init>(Lh1/P;Lu2/i;LD2/e;Lu2/d;)V

    invoke-virtual {v4, v5, v0}, Lh1/Z;->b(LD2/c;Lw2/c;)Ljava/lang/Object;

    move-result-object p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-ne p0, v1, :cond_5

    goto/16 :goto_9

    :cond_5
    move-object v8, p2

    move-object p2, p0

    move-object p0, v8

    goto :goto_7

    :goto_2
    move-object p1, p0

    goto :goto_3

    :catchall_1
    move-exception p0

    goto :goto_2

    :goto_3
    move-object p0, p2

    goto :goto_6

    :catchall_2
    move-exception p1

    goto :goto_3

    :cond_6
    :try_start_4
    instance-of v7, v2, Lh1/T;

    if-eqz v7, :cond_7

    goto :goto_4

    :cond_7
    instance-of v6, v2, Lh1/c0;

    :goto_4
    if-eqz v6, :cond_a

    iget-object v6, p1, Lh1/S;->c:Lh1/a0;

    if-ne v2, v6, :cond_9

    iput-object p1, v0, Lh1/u;->d:Ljava/lang/Object;

    iput-object p0, v0, Lh1/u;->e:Lh1/P;

    iput-object p2, v0, Lh1/u;->f:LQ2/n;

    iput v5, v0, Lh1/u;->i:I

    invoke-virtual {p0, v0}, Lh1/P;->g(Lw2/c;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_8

    goto :goto_9

    :cond_8
    :goto_5
    iget-object v2, p1, Lh1/S;->a:Lw2/i;

    iget-object p1, p1, Lh1/S;->d:Lu2/i;

    iput-object p2, v0, Lh1/u;->d:Ljava/lang/Object;

    iput-object v3, v0, Lh1/u;->e:Lh1/P;

    iput-object v3, v0, Lh1/u;->f:LQ2/n;

    iput v4, v0, Lh1/u;->i:I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :try_start_5
    invoke-virtual {p0}, Lh1/P;->f()Lh1/Z;

    move-result-object v4

    new-instance v5, Lh1/I;

    invoke-direct {v5, p0, p1, v2, v3}, Lh1/I;-><init>(Lh1/P;Lu2/i;LD2/e;Lu2/d;)V

    invoke-virtual {v4, v5, v0}, Lh1/Z;->b(LD2/c;Lw2/c;)Ljava/lang/Object;

    move-result-object p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    if-ne p0, v1, :cond_5

    goto :goto_9

    :catchall_3
    move-exception p0

    goto :goto_2

    :cond_9
    :try_start_6
    const-string p0, "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$0>"

    invoke-static {p0, v2}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v2, Lh1/T;

    iget-object p0, v2, Lh1/T;->b:Ljava/lang/Throwable;

    throw p0

    :cond_a
    instance-of p0, v2, Lh1/Q;

    if-eqz p0, :cond_b

    check-cast v2, Lh1/Q;

    iget-object p0, v2, Lh1/Q;->b:Ljava/lang/Throwable;

    throw p0

    :cond_b
    new-instance p0, LB1/c;

    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    :goto_6
    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object p2

    :goto_7
    invoke-static {p2}, Lq2/l;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p1

    check-cast p0, LQ2/n;

    if-nez p1, :cond_c

    invoke-virtual {p0, p2}, LQ2/f0;->Q(Ljava/lang/Object;)Z

    goto :goto_8

    :cond_c
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p2, LQ2/p;

    const/4 v0, 0x0

    invoke-direct {p2, p1, v0}, LQ2/p;-><init>(Ljava/lang/Throwable;Z)V

    invoke-virtual {p0, p2}, LQ2/f0;->Q(Ljava/lang/Object;)Z

    :goto_8
    sget-object v1, Lq2/y;->a:Lq2/y;

    :goto_9
    return-object v1
.end method

.method public static final d(Lh1/P;ZLu2/d;)Ljava/lang/Object;
    .locals 8

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, p2, Lh1/A;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lh1/A;

    iget v1, v0, Lh1/A;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lh1/A;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Lh1/A;

    invoke-direct {v0, p0, p2}, Lh1/A;-><init>(Lh1/P;Lu2/d;)V

    :goto_0
    iget-object p2, v0, Lh1/A;->g:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lh1/A;->i:I

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v2, :cond_4

    if-eq v2, v5, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lh1/A;->d:Lh1/P;

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object p0, v0, Lh1/A;->d:Lh1/P;

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_3

    :cond_3
    iget-boolean p1, v0, Lh1/A;->f:Z

    iget-object p0, v0, Lh1/A;->e:Lh1/a0;

    iget-object v2, v0, Lh1/A;->d:Lh1/P;

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p2, p0, Lh1/P;->g:LG1/q;

    invoke-virtual {p2}, LG1/q;->a()Lh1/a0;

    move-result-object p2

    instance-of v2, p2, Lh1/c0;

    if-nez v2, :cond_c

    invoke-virtual {p0}, Lh1/P;->f()Lh1/Z;

    move-result-object v2

    iput-object p0, v0, Lh1/A;->d:Lh1/P;

    iput-object p2, v0, Lh1/A;->e:Lh1/a0;

    iput-boolean p1, v0, Lh1/A;->f:Z

    iput v5, v0, Lh1/A;->i:I

    invoke-virtual {v2}, Lh1/Z;->a()Ljava/lang/Integer;

    move-result-object v2

    if-ne v2, v1, :cond_5

    goto/16 :goto_6

    :cond_5
    move-object v7, v2

    move-object v2, p0

    move-object p0, p2

    move-object p2, v7

    :goto_1
    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    instance-of v5, p0, Lh1/c;

    if-eqz v5, :cond_6

    iget v6, p0, Lh1/a0;->a:I

    goto :goto_2

    :cond_6
    const/4 v6, -0x1

    :goto_2
    if-eqz v5, :cond_7

    if-ne p2, v6, :cond_7

    move-object v1, p0

    goto :goto_6

    :cond_7
    const/4 p0, 0x0

    if-eqz p1, :cond_9

    invoke-virtual {v2}, Lh1/P;->f()Lh1/Z;

    move-result-object p1

    new-instance p2, Lh1/B;

    invoke-direct {p2, v2, p0}, Lh1/B;-><init>(Lh1/P;Lu2/d;)V

    iput-object v2, v0, Lh1/A;->d:Lh1/P;

    iput-object p0, v0, Lh1/A;->e:Lh1/a0;

    iput v4, v0, Lh1/A;->i:I

    invoke-virtual {p1, p2, v0}, Lh1/Z;->b(LD2/c;Lw2/c;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_8

    goto :goto_6

    :cond_8
    move-object p0, v2

    :goto_3
    check-cast p2, Lq2/i;

    goto :goto_5

    :cond_9
    invoke-virtual {v2}, Lh1/P;->f()Lh1/Z;

    move-result-object p1

    new-instance p2, Lh1/C;

    invoke-direct {p2, v2, v6, p0}, Lh1/C;-><init>(Lh1/P;ILu2/d;)V

    iput-object v2, v0, Lh1/A;->d:Lh1/P;

    iput-object p0, v0, Lh1/A;->e:Lh1/a0;

    iput v3, v0, Lh1/A;->i:I

    invoke-virtual {p1, p2, v0}, Lh1/Z;->c(LD2/e;Lw2/c;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_a

    goto :goto_6

    :cond_a
    move-object p0, v2

    :goto_4
    check-cast p2, Lq2/i;

    :goto_5
    iget-object p1, p2, Lq2/i;->d:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lh1/a0;

    iget-object p1, p2, Lq2/i;->e:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_b

    iget-object p0, p0, Lh1/P;->g:LG1/q;

    invoke-virtual {p0, v1}, LG1/q;->b(Lh1/a0;)V

    :cond_b
    :goto_6
    return-object v1

    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final e(Lh1/P;ZLw2/c;)Ljava/lang/Object;
    .locals 8

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, p2, Lh1/D;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lh1/D;

    iget v1, v0, Lh1/D;->l:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lh1/D;->l:I

    goto :goto_0

    :cond_0
    new-instance v0, Lh1/D;

    invoke-direct {v0, p0, p2}, Lh1/D;-><init>(Lh1/P;Lw2/c;)V

    :goto_0
    iget-object p2, v0, Lh1/D;->j:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lh1/D;->l:I

    const/4 v3, 0x0

    const/4 v4, 0x0

    packed-switch v2, :pswitch_data_0

    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :pswitch_0
    iget-object p0, v0, Lh1/D;->f:Ljava/io/Serializable;

    check-cast p0, LE2/u;

    iget-object p1, v0, Lh1/D;->e:Ljava/lang/Object;

    check-cast p1, LE2/w;

    iget-object v0, v0, Lh1/D;->d:Ljava/lang/Object;

    check-cast v0, Lh1/b;

    :try_start_0
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p0

    goto :goto_4

    :pswitch_1
    iget-boolean p0, v0, Lh1/D;->h:Z

    iget-object p1, v0, Lh1/D;->g:LE2/w;

    iget-object v2, v0, Lh1/D;->f:Ljava/io/Serializable;

    check-cast v2, LE2/w;

    iget-object v5, v0, Lh1/D;->e:Ljava/lang/Object;

    check-cast v5, Lh1/b;

    iget-object v6, v0, Lh1/D;->d:Ljava/lang/Object;

    check-cast v6, Lh1/P;

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    iput-object p2, p1, LE2/w;->d:Ljava/lang/Object;

    new-instance p1, LE2/u;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    :try_start_1
    new-instance p2, Lh1/F;

    invoke-direct {p2, v2, v6, p1, v4}, Lh1/F;-><init>(LE2/w;Lh1/P;LE2/u;Lu2/d;)V

    iput-object v5, v0, Lh1/D;->d:Ljava/lang/Object;

    iput-object v2, v0, Lh1/D;->e:Ljava/lang/Object;

    iput-object p1, v0, Lh1/D;->f:Ljava/io/Serializable;

    iput-object v4, v0, Lh1/D;->g:LE2/w;

    const/4 v7, 0x6

    iput v7, v0, Lh1/D;->l:I

    if-eqz p0, :cond_1

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2, v0}, Lh1/F;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    goto :goto_1

    :cond_1
    invoke-virtual {v6}, Lh1/P;->f()Lh1/Z;

    move-result-object p0

    new-instance v6, Lh1/t;

    invoke-direct {v6, p2, v4}, Lh1/t;-><init>(Lh1/F;Lu2/d;)V

    invoke-virtual {p0, v6, v0}, Lh1/Z;->b(LD2/c;Lw2/c;)Ljava/lang/Object;

    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :goto_1
    if-ne p0, v1, :cond_2

    goto/16 :goto_9

    :cond_2
    move-object p0, p1

    move-object p1, v2

    :goto_2
    new-instance v1, Lh1/c;

    iget-object p1, p1, LE2/w;->d:Ljava/lang/Object;

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v3

    :cond_3
    iget p0, p0, LE2/u;->d:I

    invoke-direct {v1, p1, v3, p0}, Lh1/c;-><init>(Ljava/lang/Object;II)V

    goto/16 :goto_9

    :goto_3
    move-object v0, v5

    goto :goto_4

    :catchall_1
    move-exception p0

    goto :goto_3

    :goto_4
    invoke-static {v0, p0}, Lq2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    throw v0

    :pswitch_2
    iget-boolean p1, v0, Lh1/D;->h:Z

    iget-object p0, v0, Lh1/D;->d:Ljava/lang/Object;

    check-cast p0, Lh1/P;

    :try_start_2
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_2
    .catch Lh1/b; {:try_start_2 .. :try_end_2} :catch_0

    goto/16 :goto_8

    :catch_0
    move-exception p2

    goto/16 :goto_a

    :pswitch_3
    iget-boolean p1, v0, Lh1/D;->h:Z

    iget-object p0, v0, Lh1/D;->d:Ljava/lang/Object;

    check-cast p0, Lh1/P;

    :try_start_3
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_3
    .catch Lh1/b; {:try_start_3 .. :try_end_3} :catch_0

    goto/16 :goto_7

    :pswitch_4
    iget p0, v0, Lh1/D;->i:I

    iget-boolean p1, v0, Lh1/D;->h:Z

    iget-object v1, v0, Lh1/D;->e:Ljava/lang/Object;

    iget-object v2, v0, Lh1/D;->d:Ljava/lang/Object;

    check-cast v2, Lh1/P;

    :try_start_4
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_4
    .catch Lh1/b; {:try_start_4 .. :try_end_4} :catch_1

    goto :goto_6

    :catch_1
    move-exception p2

    move-object p0, v2

    goto/16 :goto_a

    :pswitch_5
    iget-boolean p1, v0, Lh1/D;->h:Z

    iget-object p0, v0, Lh1/D;->d:Ljava/lang/Object;

    check-cast p0, Lh1/P;

    :try_start_5
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_5
    .catch Lh1/b; {:try_start_5 .. :try_end_5} :catch_0

    goto :goto_5

    :pswitch_6
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    if-eqz p1, :cond_7

    :try_start_6
    iput-object p0, v0, Lh1/D;->d:Ljava/lang/Object;

    iput-boolean p1, v0, Lh1/D;->h:Z

    const/4 p2, 0x1

    iput p2, v0, Lh1/D;->l:I

    invoke-virtual {p0, v0}, Lh1/P;->h(Lw2/c;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_4

    goto :goto_9

    :cond_4
    :goto_5
    if-eqz p2, :cond_5

    invoke-virtual {p2}, Ljava/lang/Object;->hashCode()I

    move-result v3

    :cond_5
    invoke-virtual {p0}, Lh1/P;->f()Lh1/Z;

    move-result-object v2

    iput-object p0, v0, Lh1/D;->d:Ljava/lang/Object;

    iput-object p2, v0, Lh1/D;->e:Ljava/lang/Object;

    iput-boolean p1, v0, Lh1/D;->h:Z

    iput v3, v0, Lh1/D;->i:I

    const/4 v4, 0x2

    iput v4, v0, Lh1/D;->l:I

    invoke-virtual {v2}, Lh1/Z;->a()Ljava/lang/Integer;

    move-result-object v2
    :try_end_6
    .catch Lh1/b; {:try_start_6 .. :try_end_6} :catch_0

    if-ne v2, v1, :cond_6

    goto :goto_9

    :cond_6
    move-object v1, p2

    move-object p2, v2

    move-object v2, p0

    move p0, v3

    :goto_6
    :try_start_7
    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    new-instance v3, Lh1/c;

    invoke-direct {v3, v1, p0, p2}, Lh1/c;-><init>(Ljava/lang/Object;II)V
    :try_end_7
    .catch Lh1/b; {:try_start_7 .. :try_end_7} :catch_1

    move-object v1, v3

    goto :goto_9

    :cond_7
    :try_start_8
    invoke-virtual {p0}, Lh1/P;->f()Lh1/Z;

    move-result-object p2

    iput-object p0, v0, Lh1/D;->d:Ljava/lang/Object;

    iput-boolean p1, v0, Lh1/D;->h:Z

    const/4 v2, 0x3

    iput v2, v0, Lh1/D;->l:I

    invoke-virtual {p2}, Lh1/Z;->a()Ljava/lang/Integer;

    move-result-object p2

    if-ne p2, v1, :cond_8

    goto :goto_9

    :cond_8
    :goto_7
    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0}, Lh1/P;->f()Lh1/Z;

    move-result-object v2

    new-instance v3, Lh1/E;

    invoke-direct {v3, p0, p2, v4}, Lh1/E;-><init>(Lh1/P;ILu2/d;)V

    iput-object p0, v0, Lh1/D;->d:Ljava/lang/Object;

    iput-boolean p1, v0, Lh1/D;->h:Z

    const/4 p2, 0x4

    iput p2, v0, Lh1/D;->l:I

    invoke-virtual {v2, v3, v0}, Lh1/Z;->c(LD2/e;Lw2/c;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_9

    goto :goto_9

    :cond_9
    :goto_8
    check-cast p2, Lh1/c;
    :try_end_8
    .catch Lh1/b; {:try_start_8 .. :try_end_8} :catch_0

    move-object v1, p2

    :goto_9
    return-object v1

    :goto_a
    new-instance v1, LE2/w;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iget-object v2, p0, Lh1/P;->b:LI0/E;

    iput-object p0, v0, Lh1/D;->d:Ljava/lang/Object;

    iput-object p2, v0, Lh1/D;->e:Ljava/lang/Object;

    iput-object v1, v0, Lh1/D;->f:Ljava/io/Serializable;

    iput-object v1, v0, Lh1/D;->g:LE2/w;

    iput-boolean p1, v0, Lh1/D;->h:Z

    const/4 p0, 0x5

    iput p0, v0, Lh1/D;->l:I

    throw p2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final a(LD2/e;Lu2/d;)Ljava/lang/Object;
    .locals 3

    invoke-interface {p2}, Lu2/d;->getContext()Lu2/i;

    move-result-object v0

    sget-object v1, Lh1/d0;->d:Lh1/d0;

    invoke-interface {v0, v1}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v0

    check-cast v0, Lh1/e0;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0}, Lh1/e0;->a(Lh1/P;)V

    :cond_0
    new-instance v1, Lh1/e0;

    invoke-direct {v1, v0, p0}, Lh1/e0;-><init>(Lh1/e0;Lh1/P;)V

    new-instance v0, Lh1/K;

    const/4 v2, 0x0

    invoke-direct {v0, p0, p1, v2}, Lh1/K;-><init>(Lh1/P;LD2/e;Lu2/d;)V

    invoke-static {v1, v0, p2}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final b()LT2/f;
    .locals 1

    iget-object v0, p0, Lh1/P;->f:LT2/b;

    return-object v0
.end method

.method public final f()Lh1/Z;
    .locals 1

    iget-object v0, p0, Lh1/P;->j:Lq2/n;

    invoke-virtual {v0}, Lq2/n;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh1/Z;

    return-object v0
.end method

.method public final g(Lw2/c;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p1, Lh1/z;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lh1/z;

    iget v1, v0, Lh1/z;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lh1/z;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, Lh1/z;

    invoke-direct {v0, p0, p1}, Lh1/z;-><init>(Lh1/P;Lw2/c;)V

    :goto_0
    iget-object p1, v0, Lh1/z;->f:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lh1/z;->h:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget v1, v0, Lh1/z;->e:I

    iget-object v0, v0, Lh1/z;->d:Lh1/P;

    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v2, v0, Lh1/z;->d:Lh1/P;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lh1/P;->f()Lh1/Z;

    move-result-object p1

    iput-object p0, v0, Lh1/z;->d:Lh1/P;

    iput v4, v0, Lh1/z;->h:I

    invoke-virtual {p1}, Lh1/Z;->a()Ljava/lang/Integer;

    move-result-object p1

    if-ne p1, v1, :cond_4

    return-object v1

    :cond_4
    move-object v2, p0

    :goto_1
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    :try_start_1
    iget-object v4, v2, Lh1/P;->h:Lh1/m;

    iput-object v2, v0, Lh1/z;->d:Lh1/P;

    iput p1, v0, Lh1/z;->e:I

    iput v3, v0, Lh1/z;->h:I

    invoke-virtual {v4, v0}, Lh1/m;->k(Lw2/c;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne p1, v1, :cond_5

    return-object v1

    :cond_5
    :goto_2
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :goto_3
    move v1, p1

    move-object p1, v0

    move-object v0, v2

    goto :goto_4

    :catchall_1
    move-exception v0

    goto :goto_3

    :goto_4
    iget-object v0, v0, Lh1/P;->g:LG1/q;

    new-instance v2, Lh1/T;

    invoke-direct {v2, p1, v1}, Lh1/T;-><init>(Ljava/lang/Throwable;I)V

    invoke-virtual {v0, v2}, LG1/q;->b(Lh1/a0;)V

    throw p1
.end method

.method public final h(Lw2/c;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lh1/P;->i:Lq2/n;

    invoke-virtual {v0}, Lq2/n;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj1/i;

    new-instance v1, Lh1/b0;

    const/4 v2, 0x3

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3}, Lw2/i;-><init>(ILu2/d;)V

    invoke-virtual {v0, v1, p1}, Lj1/i;->a(Lh1/b0;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final i(Ljava/lang/Object;ZLw2/c;)Ljava/lang/Object;
    .locals 11

    instance-of v0, p3, Lh1/N;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lh1/N;

    iget v1, v0, Lh1/N;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lh1/N;->g:I

    goto :goto_0

    :cond_0
    new-instance v0, Lh1/N;

    invoke-direct {v0, p0, p3}, Lh1/N;-><init>(Lh1/P;Lw2/c;)V

    :goto_0
    iget-object p3, v0, Lh1/N;->e:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lh1/N;->g:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lh1/N;->d:LE2/u;

    invoke-static {p3}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Lq2/a;->e(Ljava/lang/Object;)V

    new-instance p3, LE2/u;

    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    iget-object v2, p0, Lh1/P;->i:Lq2/n;

    invoke-virtual {v2}, Lq2/n;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lj1/i;

    new-instance v10, Lh1/O;

    const/4 v9, 0x0

    move-object v4, v10

    move-object v5, p3

    move-object v6, p0

    move-object v7, p1

    move v8, p2

    invoke-direct/range {v4 .. v9}, Lh1/O;-><init>(LE2/u;Lh1/P;Ljava/lang/Object;ZLu2/d;)V

    iput-object p3, v0, Lh1/N;->d:LE2/u;

    iput v3, v0, Lh1/N;->g:I

    invoke-virtual {v2, v10, v0}, Lj1/i;->b(Lh1/O;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    move-object p1, p3

    :goto_1
    iget p1, p1, LE2/u;->d:I

    new-instance p2, Ljava/lang/Integer;

    invoke-direct {p2, p1}, Ljava/lang/Integer;-><init>(I)V

    return-object p2
.end method
