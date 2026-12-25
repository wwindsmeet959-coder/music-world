.class public final Lt0/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lv0/t;

.field public final b:LL/d;

.field public final c:LL/d;

.field public final d:LL/d;

.field public final e:LL/d;

.field public f:Z


# direct methods
.method public constructor <init>(Lv0/t;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lt0/c;->a:Lv0/t;

    new-instance p1, LL/d;

    const/16 v0, 0x10

    new-array v1, v0, [Lu0/c;

    invoke-direct {p1, v1}, LL/d;-><init>([Ljava/lang/Object;)V

    iput-object p1, p0, Lt0/c;->b:LL/d;

    new-instance p1, LL/d;

    new-array v1, v0, [Lt0/g;

    invoke-direct {p1, v1}, LL/d;-><init>([Ljava/lang/Object;)V

    iput-object p1, p0, Lt0/c;->c:LL/d;

    new-instance p1, LL/d;

    new-array v1, v0, [Lu0/D;

    invoke-direct {p1, v1}, LL/d;-><init>([Ljava/lang/Object;)V

    iput-object p1, p0, Lt0/c;->d:LL/d;

    new-instance p1, LL/d;

    new-array v0, v0, [Lt0/g;

    invoke-direct {p1, v0}, LL/d;-><init>([Ljava/lang/Object;)V

    iput-object p1, p0, Lt0/c;->e:LL/d;

    return-void
.end method

.method public static b(LV/p;Lt0/g;Ljava/util/HashSet;)V
    .locals 10

    iget-object p0, p0, LV/p;->d:LV/p;

    iget-boolean v0, p0, LV/p;->p:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_c

    new-instance v0, LL/d;

    const/16 v2, 0x10

    new-array v3, v2, [LV/p;

    invoke-direct {v0, v3}, LL/d;-><init>([Ljava/lang/Object;)V

    iget-object v3, p0, LV/p;->i:LV/p;

    if-nez v3, :cond_0

    invoke-static {v0, p0}, Lu0/f;->b(LL/d;LV/p;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v3}, LL/d;->c(Ljava/lang/Object;)V

    :goto_0
    invoke-virtual {v0}, LL/d;->m()Z

    move-result p0

    if-eqz p0, :cond_b

    iget p0, v0, LL/d;->f:I

    const/4 v3, 0x1

    sub-int/2addr p0, v3

    invoke-virtual {v0, p0}, LL/d;->o(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LV/p;

    iget v4, p0, LV/p;->g:I

    and-int/lit8 v4, v4, 0x20

    if-eqz v4, :cond_a

    move-object v4, p0

    :goto_1
    if-eqz v4, :cond_a

    iget v5, v4, LV/p;->f:I

    and-int/lit8 v5, v5, 0x20

    if-eqz v5, :cond_9

    move-object v6, v1

    move-object v5, v4

    :goto_2
    if-eqz v5, :cond_9

    instance-of v7, v5, Lt0/d;

    if-eqz v7, :cond_2

    check-cast v5, Lt0/d;

    instance-of v7, v5, Lu0/c;

    if-eqz v7, :cond_1

    move-object v7, v5

    check-cast v7, Lu0/c;

    iget-object v8, v7, Lu0/c;->q:LV/o;

    instance-of v8, v8, Lt/T;

    if-eqz v8, :cond_1

    iget-object v7, v7, Lu0/c;->s:Ljava/util/HashSet;

    invoke-virtual {v7, p1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_1

    invoke-virtual {p2, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_1
    invoke-interface {v5}, Lt0/d;->i()Ld1/r;

    move-result-object v5

    invoke-virtual {v5, p1}, Ld1/r;->e(Lt0/g;)Z

    move-result v5

    if-eqz v5, :cond_8

    goto :goto_0

    :cond_2
    iget v7, v5, LV/p;->f:I

    and-int/lit8 v7, v7, 0x20

    if-eqz v7, :cond_8

    instance-of v7, v5, Lu0/n;

    if-eqz v7, :cond_8

    move-object v7, v5

    check-cast v7, Lu0/n;

    iget-object v7, v7, Lu0/n;->r:LV/p;

    const/4 v8, 0x0

    :goto_3
    if-eqz v7, :cond_7

    iget v9, v7, LV/p;->f:I

    and-int/lit8 v9, v9, 0x20

    if-eqz v9, :cond_6

    add-int/lit8 v8, v8, 0x1

    if-ne v8, v3, :cond_3

    move-object v5, v7

    goto :goto_4

    :cond_3
    if-nez v6, :cond_4

    new-instance v6, LL/d;

    new-array v9, v2, [LV/p;

    invoke-direct {v6, v9}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_4
    if-eqz v5, :cond_5

    invoke-virtual {v6, v5}, LL/d;->c(Ljava/lang/Object;)V

    move-object v5, v1

    :cond_5
    invoke-virtual {v6, v7}, LL/d;->c(Ljava/lang/Object;)V

    :cond_6
    :goto_4
    iget-object v7, v7, LV/p;->i:LV/p;

    goto :goto_3

    :cond_7
    if-ne v8, v3, :cond_8

    goto :goto_2

    :cond_8
    invoke-static {v6}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v5

    goto :goto_2

    :cond_9
    iget-object v4, v4, LV/p;->i:LV/p;

    goto :goto_1

    :cond_a
    invoke-static {v0, p0}, Lu0/f;->b(LL/d;LV/p;)V

    goto/16 :goto_0

    :cond_b
    return-void

    :cond_c
    const-string p0, "visitSubtreeIf called on an unattached node"

    invoke-static {p0}, Ld1/r;->r(Ljava/lang/String;)V

    throw v1
.end method


# virtual methods
.method public final a()V
    .locals 3

    iget-boolean v0, p0, Lt0/c;->f:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, Lt0/c;->f:Z

    new-instance v0, Lp/K;

    const/4 v1, 0x3

    invoke-direct {v0, v1, p0}, Lp/K;-><init>(ILjava/lang/Object;)V

    iget-object v1, p0, Lt0/c;->a:Lv0/t;

    iget-object v1, v1, Lv0/t;->s0:LL/d;

    invoke-virtual {v1, v0}, LL/d;->i(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    invoke-virtual {v1, v0}, LL/d;->c(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method
