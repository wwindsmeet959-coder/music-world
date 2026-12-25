.class public final Lu0/D;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ/j;
.implements Lu0/g0;
.implements Lu0/k;


# static fields
.field public static final J:Lu0/A;

.field public static final K:Lu0/z;

.field public static final L:LE0/o;


# instance fields
.field public A:Ls0/D;

.field public B:Lu0/Z;

.field public C:Z

.field public D:LV/q;

.field public E:LV/q;

.field public F:Z

.field public G:Z

.field public H:I

.field public I:I

.field public final d:Z

.field public e:I

.field public f:Lu0/D;

.field public g:I

.field public final h:LA/A;

.field public i:LL/d;

.field public j:Z

.field public k:Lu0/D;

.field public l:Lv0/t;

.field public m:I

.field public n:Z

.field public o:LB0/i;

.field public final p:LL/d;

.field public q:Z

.field public r:Ls0/H;

.field public s:LA/A;

.field public t:LP0/b;

.field public u:LP0/k;

.field public v:Lv0/N0;

.field public w:LJ/w;

.field public x:Z

.field public final y:LJ/t;

.field public final z:Lu0/K;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lu0/A;

    const-string v1, "Undefined intrinsics block and it is required"

    invoke-direct {v0, v1}, Lu0/B;-><init>(Ljava/lang/String;)V

    sput-object v0, Lu0/D;->J:Lu0/A;

    new-instance v0, Lu0/z;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lu0/D;->K:Lu0/z;

    new-instance v0, LE0/o;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, LE0/o;-><init>(I)V

    sput-object v0, Lu0/D;->L:LE0/o;

    return-void
.end method

.method public constructor <init>(ZI)V
    .locals 3

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Lu0/D;->d:Z

    .line 5
    iput p2, p0, Lu0/D;->e:I

    .line 6
    new-instance p1, LA/A;

    .line 7
    new-instance p2, LL/d;

    const/16 v0, 0x10

    new-array v1, v0, [Lu0/D;

    invoke-direct {p2, v1}, LL/d;-><init>([Ljava/lang/Object;)V

    .line 8
    new-instance v1, Lp/K;

    const/4 v2, 0x4

    invoke-direct {v1, v2, p0}, Lp/K;-><init>(ILjava/lang/Object;)V

    const/16 v2, 0x17

    invoke-direct {p1, p2, v1, v2}, LA/A;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    iput-object p1, p0, Lu0/D;->h:LA/A;

    .line 9
    new-instance p1, LL/d;

    new-array p2, v0, [Lu0/D;

    invoke-direct {p1, p2}, LL/d;-><init>([Ljava/lang/Object;)V

    .line 10
    iput-object p1, p0, Lu0/D;->p:LL/d;

    const/4 p1, 0x1

    .line 11
    iput-boolean p1, p0, Lu0/D;->q:Z

    .line 12
    sget-object p2, Lu0/D;->J:Lu0/A;

    iput-object p2, p0, Lu0/D;->r:Ls0/H;

    .line 13
    sget-object p2, Lu0/G;->a:LP0/c;

    .line 14
    iput-object p2, p0, Lu0/D;->t:LP0/b;

    .line 15
    sget-object p2, LP0/k;->d:LP0/k;

    iput-object p2, p0, Lu0/D;->u:LP0/k;

    .line 16
    sget-object p2, Lu0/D;->K:Lu0/z;

    iput-object p2, p0, Lu0/D;->v:Lv0/N0;

    .line 17
    sget-object p2, LJ/w;->a:LJ/v;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    sget-object p2, LJ/v;->b:LR/d;

    .line 19
    iput-object p2, p0, Lu0/D;->w:LJ/w;

    const/4 p2, 0x3

    .line 20
    iput p2, p0, Lu0/D;->H:I

    .line 21
    iput p2, p0, Lu0/D;->I:I

    .line 22
    new-instance p2, LJ/t;

    invoke-direct {p2, p0}, LJ/t;-><init>(Lu0/D;)V

    iput-object p2, p0, Lu0/D;->y:LJ/t;

    .line 23
    new-instance p2, Lu0/K;

    invoke-direct {p2, p0}, Lu0/K;-><init>(Lu0/D;)V

    iput-object p2, p0, Lu0/D;->z:Lu0/K;

    .line 24
    iput-boolean p1, p0, Lu0/D;->C:Z

    .line 25
    sget-object p1, LV/n;->a:LV/n;

    iput-object p1, p0, Lu0/D;->D:LV/q;

    return-void
.end method

.method public constructor <init>(ZII)V
    .locals 0

    const/4 p3, 0x1

    and-int/2addr p2, p3

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 1
    :cond_0
    sget-object p2, LB0/j;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p2, p3}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    move-result p2

    .line 2
    invoke-direct {p0, p1, p2}, Lu0/D;-><init>(ZI)V

    return-void
.end method

.method public static P(Lu0/D;ZI)V
    .locals 4

    and-int/lit8 v0, p2, 0x1

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move p1, v1

    :cond_0
    and-int/lit8 v0, p2, 0x2

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    move v0, v2

    goto :goto_0

    :cond_1
    move v0, v1

    :goto_0
    and-int/lit8 p2, p2, 0x4

    if-eqz p2, :cond_2

    move v1, v2

    :cond_2
    iget-object p2, p0, Lu0/D;->f:Lu0/D;

    if-eqz p2, :cond_b

    iget-object p2, p0, Lu0/D;->l:Lv0/t;

    if-nez p2, :cond_3

    goto :goto_3

    :cond_3
    iget-boolean v3, p0, Lu0/D;->n:Z

    if-nez v3, :cond_a

    iget-boolean v3, p0, Lu0/D;->d:Z

    if-nez v3, :cond_a

    invoke-virtual {p2, p0, v2, p1, v0}, Lv0/t;->z(Lu0/D;ZZZ)V

    if-eqz v1, :cond_a

    iget-object p0, p0, Lu0/D;->z:Lu0/K;

    iget-object p0, p0, Lu0/K;->s:Lu0/I;

    invoke-static {p0}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object p0, p0, Lu0/I;->z:Lu0/K;

    iget-object p2, p0, Lu0/K;->a:Lu0/D;

    invoke-virtual {p2}, Lu0/D;->s()Lu0/D;

    move-result-object p2

    iget-object p0, p0, Lu0/K;->a:Lu0/D;

    iget p0, p0, Lu0/D;->H:I

    if-eqz p2, :cond_a

    const/4 v0, 0x3

    if-eq p0, v0, :cond_a

    :goto_1
    iget v0, p2, Lu0/D;->H:I

    if-ne v0, p0, :cond_5

    invoke-virtual {p2}, Lu0/D;->s()Lu0/D;

    move-result-object v0

    if-nez v0, :cond_4

    goto :goto_2

    :cond_4
    move-object p2, v0

    goto :goto_1

    :cond_5
    :goto_2
    invoke-static {p0}, Lo/j;->b(I)I

    move-result p0

    if-eqz p0, :cond_8

    if-ne p0, v2, :cond_7

    iget-object p0, p2, Lu0/D;->f:Lu0/D;

    if-eqz p0, :cond_6

    invoke-virtual {p2, p1}, Lu0/D;->O(Z)V

    goto :goto_3

    :cond_6
    invoke-virtual {p2, p1}, Lu0/D;->Q(Z)V

    goto :goto_3

    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Intrinsics isn\'t used by the parent"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_8
    iget-object p0, p2, Lu0/D;->f:Lu0/D;

    const/4 v0, 0x6

    if-eqz p0, :cond_9

    invoke-static {p2, p1, v0}, Lu0/D;->P(Lu0/D;ZI)V

    goto :goto_3

    :cond_9
    invoke-static {p2, p1, v0}, Lu0/D;->R(Lu0/D;ZI)V

    :cond_a
    :goto_3
    return-void

    :cond_b
    const-string p0, "Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope"

    invoke-static {p0}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0
.end method

.method public static R(Lu0/D;ZI)V
    .locals 4

    and-int/lit8 v0, p2, 0x1

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move p1, v1

    :cond_0
    and-int/lit8 v0, p2, 0x2

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    move v0, v2

    goto :goto_0

    :cond_1
    move v0, v1

    :goto_0
    and-int/lit8 p2, p2, 0x4

    if-eqz p2, :cond_2

    move p2, v2

    goto :goto_1

    :cond_2
    move p2, v1

    :goto_1
    iget-boolean v3, p0, Lu0/D;->n:Z

    if-nez v3, :cond_8

    iget-boolean v3, p0, Lu0/D;->d:Z

    if-nez v3, :cond_8

    iget-object v3, p0, Lu0/D;->l:Lv0/t;

    if-nez v3, :cond_3

    goto :goto_4

    :cond_3
    invoke-virtual {v3, p0, v1, p1, v0}, Lv0/t;->z(Lu0/D;ZZZ)V

    if-eqz p2, :cond_8

    iget-object p0, p0, Lu0/D;->z:Lu0/K;

    iget-object p0, p0, Lu0/K;->r:Lu0/J;

    iget-object p0, p0, Lu0/J;->H:Lu0/K;

    iget-object p2, p0, Lu0/K;->a:Lu0/D;

    invoke-virtual {p2}, Lu0/D;->s()Lu0/D;

    move-result-object p2

    iget-object p0, p0, Lu0/K;->a:Lu0/D;

    iget p0, p0, Lu0/D;->H:I

    if-eqz p2, :cond_8

    const/4 v0, 0x3

    if-eq p0, v0, :cond_8

    :goto_2
    iget v0, p2, Lu0/D;->H:I

    if-ne v0, p0, :cond_5

    invoke-virtual {p2}, Lu0/D;->s()Lu0/D;

    move-result-object v0

    if-nez v0, :cond_4

    goto :goto_3

    :cond_4
    move-object p2, v0

    goto :goto_2

    :cond_5
    :goto_3
    invoke-static {p0}, Lo/j;->b(I)I

    move-result p0

    if-eqz p0, :cond_7

    if-ne p0, v2, :cond_6

    invoke-virtual {p2, p1}, Lu0/D;->Q(Z)V

    goto :goto_4

    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Intrinsics isn\'t used by the parent"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_7
    const/4 p0, 0x6

    invoke-static {p2, p1, p0}, Lu0/D;->R(Lu0/D;ZI)V

    :cond_8
    :goto_4
    return-void
.end method

.method public static S(Lu0/D;)V
    .locals 4

    iget-object v0, p0, Lu0/D;->z:Lu0/K;

    iget v0, v0, Lu0/K;->c:I

    sget-object v1, Lu0/C;->a:[I

    invoke-static {v0}, Lo/j;->b(I)I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    iget-object v2, p0, Lu0/D;->z:Lu0/K;

    if-ne v0, v1, :cond_4

    iget-boolean v0, v2, Lu0/K;->g:Z

    const/4 v3, 0x6

    if-eqz v0, :cond_0

    invoke-static {p0, v1, v3}, Lu0/D;->P(Lu0/D;ZI)V

    goto :goto_0

    :cond_0
    iget-boolean v0, v2, Lu0/K;->h:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0, v1}, Lu0/D;->O(Z)V

    :cond_1
    iget-boolean v0, v2, Lu0/K;->d:Z

    if-eqz v0, :cond_2

    invoke-static {p0, v1, v3}, Lu0/D;->R(Lu0/D;ZI)V

    goto :goto_0

    :cond_2
    iget-boolean v0, v2, Lu0/K;->e:Z

    if-eqz v0, :cond_3

    invoke-virtual {p0, v1}, Lu0/D;->Q(Z)V

    :cond_3
    :goto_0
    return-void

    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    iget v0, v2, Lu0/K;->c:I

    invoke-static {v0}, Lm0/a;->m(I)Ljava/lang/String;

    move-result-object v0

    const-string v1, "Unexpected state "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public final A()V
    .locals 3

    iget-object v0, p0, Lu0/D;->f:Lu0/D;

    const/4 v1, 0x0

    const/4 v2, 0x7

    if-eqz v0, :cond_0

    invoke-static {p0, v1, v2}, Lu0/D;->P(Lu0/D;ZI)V

    goto :goto_0

    :cond_0
    invoke-static {p0, v1, v2}, Lu0/D;->R(Lu0/D;ZI)V

    :goto_0
    return-void
.end method

.method public final B()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, Lu0/D;->o:LB0/i;

    invoke-static {p0}, Lu0/G;->a(Lu0/D;)Lu0/f0;

    move-result-object v0

    check-cast v0, Lv0/t;

    invoke-virtual {v0}, Lv0/t;->B()V

    return-void
.end method

.method public final C()V
    .locals 1

    iget v0, p0, Lu0/D;->g:I

    if-lez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, Lu0/D;->j:Z

    :cond_0
    iget-boolean v0, p0, Lu0/D;->d:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lu0/D;->k:Lu0/D;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lu0/D;->C()V

    :cond_1
    return-void
.end method

.method public final D()Z
    .locals 1

    iget-object v0, p0, Lu0/D;->l:Lv0/t;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final E()Z
    .locals 1

    iget-object v0, p0, Lu0/D;->z:Lu0/K;

    iget-object v0, v0, Lu0/K;->r:Lu0/J;

    iget-boolean v0, v0, Lu0/J;->t:Z

    return v0
.end method

.method public final F()Z
    .locals 1

    invoke-virtual {p0}, Lu0/D;->D()Z

    move-result v0

    return v0
.end method

.method public final G()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lu0/D;->z:Lu0/K;

    iget-object v0, v0, Lu0/K;->s:Lu0/I;

    if-eqz v0, :cond_0

    iget-boolean v0, v0, Lu0/I;->r:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public final H()V
    .locals 6

    iget v0, p0, Lu0/D;->H:I

    const/4 v1, 0x3

    if-ne v0, v1, :cond_0

    invoke-virtual {p0}, Lu0/D;->g()V

    :cond_0
    iget-object v0, p0, Lu0/D;->z:Lu0/K;

    iget-object v0, v0, Lu0/K;->s:Lu0/I;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    const/4 v1, 0x1

    const/4 v2, 0x0

    :try_start_0
    iput-boolean v1, v0, Lu0/I;->i:Z

    iget-boolean v1, v0, Lu0/I;->m:Z

    if-eqz v1, :cond_2

    iput-boolean v2, v0, Lu0/I;->y:Z

    iget-boolean v1, v0, Lu0/I;->r:Z

    iget-wide v3, v0, Lu0/I;->p:J

    iget-object v5, v0, Lu0/I;->q:LD2/c;

    invoke-virtual {v0, v3, v4, v5}, Lu0/I;->C0(JLD2/c;)V

    if-eqz v1, :cond_1

    iget-boolean v1, v0, Lu0/I;->y:Z

    if-nez v1, :cond_1

    iget-object v1, v0, Lu0/I;->z:Lu0/K;

    iget-object v1, v1, Lu0/K;->a:Lu0/D;

    invoke-virtual {v1}, Lu0/D;->s()Lu0/D;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1, v2}, Lu0/D;->O(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_1
    :goto_0
    iput-boolean v2, v0, Lu0/I;->i:Z

    return-void

    :cond_2
    :try_start_1
    const-string v1, "replace() called on item that was not placed"

    invoke-static {v1}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 v1, 0x0

    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_1
    iput-boolean v2, v0, Lu0/I;->i:Z

    throw v1
.end method

.method public final I(III)V
    .locals 5

    if-ne p1, p2, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-ge v0, p3, :cond_3

    if-le p1, p2, :cond_1

    add-int v1, p1, v0

    goto :goto_1

    :cond_1
    move v1, p1

    :goto_1
    if-le p1, p2, :cond_2

    add-int v2, p2, v0

    goto :goto_2

    :cond_2
    add-int v2, p2, p3

    add-int/lit8 v2, v2, -0x2

    :goto_2
    iget-object v3, p0, Lu0/D;->h:LA/A;

    iget-object v4, v3, LA/A;->e:Ljava/lang/Object;

    check-cast v4, LL/d;

    invoke-virtual {v4, v1}, LL/d;->o(I)Ljava/lang/Object;

    move-result-object v1

    iget-object v4, v3, LA/A;->f:Ljava/lang/Object;

    check-cast v4, Lp/K;

    invoke-virtual {v4}, Lp/K;->a()Ljava/lang/Object;

    check-cast v1, Lu0/D;

    iget-object v3, v3, LA/A;->e:Ljava/lang/Object;

    check-cast v3, LL/d;

    invoke-virtual {v3, v2, v1}, LL/d;->a(ILjava/lang/Object;)V

    invoke-virtual {v4}, Lp/K;->a()Ljava/lang/Object;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_3
    invoke-virtual {p0}, Lu0/D;->K()V

    invoke-virtual {p0}, Lu0/D;->C()V

    invoke-virtual {p0}, Lu0/D;->A()V

    return-void
.end method

.method public final J(Lu0/D;)V
    .locals 4

    iget-object v0, p1, Lu0/D;->z:Lu0/K;

    iget v0, v0, Lu0/K;->n:I

    if-lez v0, :cond_0

    iget-object v0, p0, Lu0/D;->z:Lu0/K;

    iget v1, v0, Lu0/K;->n:I

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {v0, v1}, Lu0/K;->b(I)V

    :cond_0
    iget-object v0, p0, Lu0/D;->l:Lv0/t;

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Lu0/D;->i()V

    :cond_1
    const/4 v0, 0x0

    iput-object v0, p1, Lu0/D;->k:Lu0/D;

    iget-object v1, p1, Lu0/D;->y:LJ/t;

    iget-object v1, v1, LJ/t;->d:Ljava/lang/Object;

    check-cast v1, Lu0/Z;

    iput-object v0, v1, Lu0/Z;->q:Lu0/Z;

    iget-boolean v1, p1, Lu0/D;->d:Z

    if-eqz v1, :cond_3

    iget v1, p0, Lu0/D;->g:I

    add-int/lit8 v1, v1, -0x1

    iput v1, p0, Lu0/D;->g:I

    iget-object p1, p1, Lu0/D;->h:LA/A;

    iget-object p1, p1, LA/A;->e:Ljava/lang/Object;

    check-cast p1, LL/d;

    iget v1, p1, LL/d;->f:I

    if-lez v1, :cond_3

    iget-object p1, p1, LL/d;->d:[Ljava/lang/Object;

    const/4 v2, 0x0

    :cond_2
    aget-object v3, p1, v2

    check-cast v3, Lu0/D;

    iget-object v3, v3, Lu0/D;->y:LJ/t;

    iget-object v3, v3, LJ/t;->d:Ljava/lang/Object;

    check-cast v3, Lu0/Z;

    iput-object v0, v3, Lu0/Z;->q:Lu0/Z;

    add-int/lit8 v2, v2, 0x1

    if-lt v2, v1, :cond_2

    :cond_3
    invoke-virtual {p0}, Lu0/D;->C()V

    invoke-virtual {p0}, Lu0/D;->K()V

    return-void
.end method

.method public final K()V
    .locals 1

    iget-boolean v0, p0, Lu0/D;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lu0/D;->s()Lu0/D;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lu0/D;->K()V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lu0/D;->q:Z

    :cond_1
    :goto_0
    return-void
.end method

.method public final L()V
    .locals 4

    iget-object v0, p0, Lu0/D;->h:LA/A;

    iget-object v1, v0, LA/A;->e:Ljava/lang/Object;

    check-cast v1, LL/d;

    iget v1, v1, LL/d;->f:I

    add-int/lit8 v1, v1, -0x1

    :goto_0
    const/4 v2, -0x1

    iget-object v3, v0, LA/A;->e:Ljava/lang/Object;

    check-cast v3, LL/d;

    if-ge v2, v1, :cond_0

    iget-object v2, v3, LL/d;->d:[Ljava/lang/Object;

    aget-object v2, v2, v1

    check-cast v2, Lu0/D;

    invoke-virtual {p0, v2}, Lu0/D;->J(Lu0/D;)V

    add-int/lit8 v1, v1, -0x1

    goto :goto_0

    :cond_0
    invoke-virtual {v3}, LL/d;->h()V

    iget-object v0, v0, LA/A;->f:Ljava/lang/Object;

    check-cast v0, Lp/K;

    invoke-virtual {v0}, Lp/K;->a()Ljava/lang/Object;

    return-void
.end method

.method public final M(II)V
    .locals 2

    if-ltz p2, :cond_1

    add-int/2addr p2, p1

    add-int/lit8 p2, p2, -0x1

    if-gt p1, p2, :cond_0

    :goto_0
    iget-object v0, p0, Lu0/D;->h:LA/A;

    iget-object v1, v0, LA/A;->e:Ljava/lang/Object;

    check-cast v1, LL/d;

    iget-object v1, v1, LL/d;->d:[Ljava/lang/Object;

    aget-object v1, v1, p2

    check-cast v1, Lu0/D;

    invoke-virtual {p0, v1}, Lu0/D;->J(Lu0/D;)V

    iget-object v1, v0, LA/A;->e:Ljava/lang/Object;

    check-cast v1, LL/d;

    invoke-virtual {v1, p2}, LL/d;->o(I)Ljava/lang/Object;

    move-result-object v1

    iget-object v0, v0, LA/A;->f:Ljava/lang/Object;

    check-cast v0, Lp/K;

    invoke-virtual {v0}, Lp/K;->a()Ljava/lang/Object;

    check-cast v1, Lu0/D;

    if-eq p2, p1, :cond_0

    add-int/lit8 p2, p2, -0x1

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "count ("

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, ") must be greater than 0"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ld1/r;->q(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final N()V
    .locals 7

    iget v0, p0, Lu0/D;->H:I

    const/4 v1, 0x3

    if-ne v0, v1, :cond_0

    invoke-virtual {p0}, Lu0/D;->g()V

    :cond_0
    iget-object v0, p0, Lu0/D;->z:Lu0/K;

    iget-object v0, v0, Lu0/K;->r:Lu0/J;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x1

    const/4 v2, 0x0

    :try_start_0
    iput-boolean v1, v0, Lu0/J;->i:Z

    iget-boolean v1, v0, Lu0/J;->m:Z

    if-eqz v1, :cond_2

    iget-boolean v1, v0, Lu0/J;->t:Z

    iget-wide v3, v0, Lu0/J;->o:J

    iget v5, v0, Lu0/J;->q:F

    iget-object v6, v0, Lu0/J;->p:LD2/c;

    invoke-virtual {v0, v3, v4, v5, v6}, Lu0/J;->D0(JFLD2/c;)V

    if-eqz v1, :cond_1

    iget-boolean v1, v0, Lu0/J;->B:Z

    if-nez v1, :cond_1

    iget-object v1, v0, Lu0/J;->H:Lu0/K;

    iget-object v1, v1, Lu0/K;->a:Lu0/D;

    invoke-virtual {v1}, Lu0/D;->s()Lu0/D;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1, v2}, Lu0/D;->Q(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_1
    :goto_0
    iput-boolean v2, v0, Lu0/J;->i:Z

    return-void

    :cond_2
    :try_start_1
    const-string v1, "replace called on unplaced item"

    invoke-static {v1}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 v1, 0x0

    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_1
    iput-boolean v2, v0, Lu0/J;->i:Z

    throw v1
.end method

.method public final O(Z)V
    .locals 2

    iget-boolean v0, p0, Lu0/D;->d:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lu0/D;->l:Lv0/t;

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    invoke-virtual {v0, p0, v1, p1}, Lv0/t;->A(Lu0/D;ZZ)V

    :cond_0
    return-void
.end method

.method public final Q(Z)V
    .locals 2

    iget-boolean v0, p0, Lu0/D;->d:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lu0/D;->l:Lv0/t;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-virtual {v0, p0, v1, p1}, Lv0/t;->A(Lu0/D;ZZ)V

    :cond_0
    return-void
.end method

.method public final T()V
    .locals 6

    invoke-virtual {p0}, Lu0/D;->v()LL/d;

    move-result-object v0

    iget v1, v0, LL/d;->f:I

    if-lez v1, :cond_2

    iget-object v0, v0, LL/d;->d:[Ljava/lang/Object;

    const/4 v2, 0x0

    :cond_0
    aget-object v3, v0, v2

    check-cast v3, Lu0/D;

    iget v4, v3, Lu0/D;->I:I

    iput v4, v3, Lu0/D;->H:I

    const/4 v5, 0x3

    if-eq v4, v5, :cond_1

    invoke-virtual {v3}, Lu0/D;->T()V

    :cond_1
    add-int/lit8 v2, v2, 0x1

    if-lt v2, v1, :cond_0

    :cond_2
    return-void
.end method

.method public final U(LP0/b;)V
    .locals 1

    iget-object v0, p0, Lu0/D;->t:LP0/b;

    invoke-static {v0, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    iput-object p1, p0, Lu0/D;->t:LP0/b;

    invoke-virtual {p0}, Lu0/D;->A()V

    invoke-virtual {p0}, Lu0/D;->s()Lu0/D;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lu0/D;->y()V

    :cond_0
    invoke-virtual {p0}, Lu0/D;->z()V

    iget-object p1, p0, Lu0/D;->y:LJ/t;

    iget-object p1, p1, LJ/t;->f:Ljava/lang/Object;

    check-cast p1, LV/p;

    :goto_0
    if-eqz p1, :cond_3

    iget v0, p1, LV/p;->f:I

    and-int/lit8 v0, v0, 0x10

    if-eqz v0, :cond_1

    move-object v0, p1

    check-cast v0, Lu0/k0;

    invoke-interface {v0}, Lu0/k0;->j()V

    goto :goto_1

    :cond_1
    instance-of v0, p1, LZ/c;

    if-eqz v0, :cond_2

    move-object v0, p1

    check-cast v0, LZ/c;

    invoke-virtual {v0}, LZ/c;->I0()V

    :cond_2
    :goto_1
    iget-object p1, p1, LV/p;->i:LV/p;

    goto :goto_0

    :cond_3
    return-void
.end method

.method public final V(Lu0/D;)V
    .locals 2

    iget-object v0, p0, Lu0/D;->f:Lu0/D;

    invoke-static {p1, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    iput-object p1, p0, Lu0/D;->f:Lu0/D;

    if-eqz p1, :cond_1

    iget-object p1, p0, Lu0/D;->z:Lu0/K;

    iget-object v0, p1, Lu0/K;->s:Lu0/I;

    if-nez v0, :cond_0

    new-instance v0, Lu0/I;

    invoke-direct {v0, p1}, Lu0/I;-><init>(Lu0/K;)V

    iput-object v0, p1, Lu0/K;->s:Lu0/I;

    :cond_0
    iget-object p1, p0, Lu0/D;->y:LJ/t;

    iget-object v0, p1, LJ/t;->d:Ljava/lang/Object;

    check-cast v0, Lu0/Z;

    iget-object p1, p1, LJ/t;->c:Ljava/lang/Object;

    check-cast p1, Lu0/t;

    iget-object p1, p1, Lu0/Z;->p:Lu0/Z;

    :goto_0
    invoke-static {v0, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lu0/Z;->Q0()V

    iget-object v0, v0, Lu0/Z;->p:Lu0/Z;

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Lu0/D;->A()V

    :cond_2
    return-void
.end method

.method public final W(Ls0/H;)V
    .locals 1

    iget-object v0, p0, Lu0/D;->r:Ls0/H;

    invoke-static {v0, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iput-object p1, p0, Lu0/D;->r:Ls0/H;

    iget-object v0, p0, Lu0/D;->s:LA/A;

    if-eqz v0, :cond_0

    iget-object v0, v0, LA/A;->f:Ljava/lang/Object;

    check-cast v0, LJ/j0;

    invoke-virtual {v0, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    :cond_0
    invoke-virtual {p0}, Lu0/D;->A()V

    :cond_1
    return-void
.end method

.method public final X(LV/q;)V
    .locals 2

    iget-boolean v0, p0, Lu0/D;->d:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lu0/D;->D:LV/q;

    sget-object v1, LV/n;->a:LV/n;

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    const/4 v1, 0x0

    if-eqz v0, :cond_4

    iget-boolean v0, p0, Lu0/D;->G:Z

    if-nez v0, :cond_3

    invoke-virtual {p0}, Lu0/D;->D()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0, p1}, Lu0/D;->d(LV/q;)V

    goto :goto_2

    :cond_2
    iput-object p1, p0, Lu0/D;->E:LV/q;

    :goto_2
    return-void

    :cond_3
    const-string p1, "modifier is updated when deactivated"

    invoke-static {p1}, Ld1/r;->q(Ljava/lang/String;)V

    throw v1

    :cond_4
    const-string p1, "Modifiers are not supported on virtual LayoutNodes"

    invoke-static {p1}, Ld1/r;->q(Ljava/lang/String;)V

    throw v1
.end method

.method public final Y()V
    .locals 6

    iget v0, p0, Lu0/D;->g:I

    if-lez v0, :cond_4

    iget-boolean v0, p0, Lu0/D;->j:Z

    if-eqz v0, :cond_4

    const/4 v0, 0x0

    iput-boolean v0, p0, Lu0/D;->j:Z

    iget-object v1, p0, Lu0/D;->i:LL/d;

    if-nez v1, :cond_0

    new-instance v1, LL/d;

    const/16 v2, 0x10

    new-array v2, v2, [Lu0/D;

    invoke-direct {v1, v2}, LL/d;-><init>([Ljava/lang/Object;)V

    iput-object v1, p0, Lu0/D;->i:LL/d;

    :cond_0
    invoke-virtual {v1}, LL/d;->h()V

    iget-object v2, p0, Lu0/D;->h:LA/A;

    iget-object v2, v2, LA/A;->e:Ljava/lang/Object;

    check-cast v2, LL/d;

    iget v3, v2, LL/d;->f:I

    if-lez v3, :cond_3

    iget-object v2, v2, LL/d;->d:[Ljava/lang/Object;

    :cond_1
    aget-object v4, v2, v0

    check-cast v4, Lu0/D;

    iget-boolean v5, v4, Lu0/D;->d:Z

    if-eqz v5, :cond_2

    invoke-virtual {v4}, Lu0/D;->v()LL/d;

    move-result-object v4

    iget v5, v1, LL/d;->f:I

    invoke-virtual {v1, v5, v4}, LL/d;->d(ILL/d;)V

    goto :goto_0

    :cond_2
    invoke-virtual {v1, v4}, LL/d;->c(Ljava/lang/Object;)V

    :goto_0
    add-int/lit8 v0, v0, 0x1

    if-lt v0, v3, :cond_1

    :cond_3
    iget-object v0, p0, Lu0/D;->z:Lu0/K;

    iget-object v1, v0, Lu0/K;->r:Lu0/J;

    const/4 v2, 0x1

    iput-boolean v2, v1, Lu0/J;->x:Z

    iget-object v0, v0, Lu0/K;->s:Lu0/I;

    if-eqz v0, :cond_4

    iput-boolean v2, v0, Lu0/I;->u:Z

    :cond_4
    return-void
.end method

.method public final a()V
    .locals 4

    invoke-virtual {p0}, Lu0/D;->D()Z

    move-result v0

    if-eqz v0, :cond_9

    iget-object v0, p0, Lu0/D;->A:Ls0/D;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, Ls0/D;->f(Z)V

    :cond_0
    iget-boolean v0, p0, Lu0/D;->G:Z

    iget-object v2, p0, Lu0/D;->y:LJ/t;

    if-eqz v0, :cond_1

    iput-boolean v1, p0, Lu0/D;->G:Z

    invoke-virtual {p0}, Lu0/D;->B()V

    goto :goto_3

    :cond_1
    iget-object v0, v2, LJ/t;->e:Ljava/lang/Object;

    check-cast v0, Lu0/n0;

    :goto_0
    if-eqz v0, :cond_3

    iget-boolean v1, v0, LV/p;->p:Z

    if-eqz v1, :cond_2

    invoke-virtual {v0}, LV/p;->D0()V

    :cond_2
    iget-object v0, v0, LV/p;->h:LV/p;

    goto :goto_0

    :cond_3
    iget-object v0, v2, LJ/t;->e:Ljava/lang/Object;

    check-cast v0, Lu0/n0;

    move-object v1, v0

    :goto_1
    if-eqz v1, :cond_5

    iget-boolean v3, v1, LV/p;->p:Z

    if-eqz v3, :cond_4

    invoke-virtual {v1}, LV/p;->F0()V

    :cond_4
    iget-object v1, v1, LV/p;->h:LV/p;

    goto :goto_1

    :cond_5
    :goto_2
    if-eqz v0, :cond_7

    iget-boolean v1, v0, LV/p;->p:Z

    if-eqz v1, :cond_6

    invoke-virtual {v0}, LV/p;->z0()V

    :cond_6
    iget-object v0, v0, LV/p;->h:LV/p;

    goto :goto_2

    :cond_7
    :goto_3
    sget-object v0, LB0/j;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    move-result v0

    iput v0, p0, Lu0/D;->e:I

    iget-object v0, v2, LJ/t;->f:Ljava/lang/Object;

    check-cast v0, LV/p;

    :goto_4
    if-eqz v0, :cond_8

    invoke-virtual {v0}, LV/p;->y0()V

    iget-object v0, v0, LV/p;->i:LV/p;

    goto :goto_4

    :cond_8
    invoke-virtual {v2}, LJ/t;->i()V

    invoke-static {p0}, Lu0/D;->S(Lu0/D;)V

    return-void

    :cond_9
    const-string v0, "onReuse is only expected on attached node"

    invoke-static {v0}, Ld1/r;->q(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final b()V
    .locals 4

    iget-object v0, p0, Lu0/D;->A:Ls0/D;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ls0/D;->b()V

    :cond_0
    iget-object v0, p0, Lu0/D;->y:LJ/t;

    iget-object v1, v0, LJ/t;->d:Ljava/lang/Object;

    check-cast v1, Lu0/Z;

    iget-object v0, v0, LJ/t;->c:Ljava/lang/Object;

    check-cast v0, Lu0/t;

    iget-object v0, v0, Lu0/Z;->p:Lu0/Z;

    :goto_0
    invoke-static {v1, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    if-eqz v1, :cond_2

    const/4 v2, 0x1

    iput-boolean v2, v1, Lu0/Z;->r:Z

    iget-object v2, v1, Lu0/Z;->E:Lp/K;

    invoke-virtual {v2}, Lp/K;->a()Ljava/lang/Object;

    iget-object v2, v1, Lu0/Z;->G:Lu0/e0;

    if-eqz v2, :cond_1

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Lu0/Z;->q1(LD2/c;Z)V

    iget-object v2, v1, Lu0/Z;->o:Lu0/D;

    invoke-virtual {v2, v3}, Lu0/D;->Q(Z)V

    :cond_1
    iget-object v1, v1, Lu0/Z;->p:Lu0/Z;

    goto :goto_0

    :cond_2
    return-void
.end method

.method public final c()V
    .locals 3

    iget-object v0, p0, Lu0/D;->A:Ls0/D;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, Ls0/D;->f(Z)V

    :cond_0
    iput-boolean v1, p0, Lu0/D;->G:Z

    iget-object v0, p0, Lu0/D;->y:LJ/t;

    iget-object v1, v0, LJ/t;->e:Ljava/lang/Object;

    check-cast v1, Lu0/n0;

    :goto_0
    if-eqz v1, :cond_2

    iget-boolean v2, v1, LV/p;->p:Z

    if-eqz v2, :cond_1

    invoke-virtual {v1}, LV/p;->D0()V

    :cond_1
    iget-object v1, v1, LV/p;->h:LV/p;

    goto :goto_0

    :cond_2
    iget-object v0, v0, LJ/t;->e:Ljava/lang/Object;

    check-cast v0, Lu0/n0;

    move-object v1, v0

    :goto_1
    if-eqz v1, :cond_4

    iget-boolean v2, v1, LV/p;->p:Z

    if-eqz v2, :cond_3

    invoke-virtual {v1}, LV/p;->F0()V

    :cond_3
    iget-object v1, v1, LV/p;->h:LV/p;

    goto :goto_1

    :cond_4
    :goto_2
    if-eqz v0, :cond_6

    iget-boolean v1, v0, LV/p;->p:Z

    if-eqz v1, :cond_5

    invoke-virtual {v0}, LV/p;->z0()V

    :cond_5
    iget-object v0, v0, LV/p;->h:LV/p;

    goto :goto_2

    :cond_6
    invoke-virtual {p0}, Lu0/D;->D()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {p0}, Lu0/D;->B()V

    :cond_7
    return-void
.end method

.method public final d(LV/q;)V
    .locals 14

    iput-object p1, p0, Lu0/D;->D:LV/q;

    iget-object v6, p0, Lu0/D;->y:LJ/t;

    iget-object v0, v6, LJ/t;->f:Ljava/lang/Object;

    check-cast v0, LV/p;

    sget-object v4, Lu0/W;->a:Lu0/V;

    const/4 v7, 0x0

    if-eq v0, v4, :cond_20

    iput-object v4, v0, LV/p;->h:LV/p;

    iput-object v0, v4, LV/p;->i:LV/p;

    iget-object v0, v6, LJ/t;->g:Ljava/lang/Object;

    move-object v8, v0

    check-cast v8, LL/d;

    const/4 v0, 0x0

    if-eqz v8, :cond_0

    iget v1, v8, LL/d;->f:I

    goto :goto_0

    :cond_0
    move v1, v0

    :goto_0
    iget-object v2, v6, LJ/t;->h:Ljava/lang/Object;

    check-cast v2, LL/d;

    const/16 v3, 0x10

    if-nez v2, :cond_1

    new-instance v2, LL/d;

    new-array v5, v3, [LV/o;

    invoke-direct {v2, v5}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_1
    move-object v9, v2

    iget v2, v9, LL/d;->f:I

    if-ge v2, v3, :cond_2

    move v2, v3

    :cond_2
    new-instance v5, LL/d;

    new-array v2, v2, [LV/q;

    invoke-direct {v5, v2}, LL/d;-><init>([Ljava/lang/Object;)V

    invoke-virtual {v5, p1}, LL/d;->c(Ljava/lang/Object;)V

    move-object p1, v7

    :goto_1
    invoke-virtual {v5}, LL/d;->m()Z

    move-result v2

    const/4 v10, 0x1

    if-eqz v2, :cond_6

    iget v2, v5, LL/d;->f:I

    sub-int/2addr v2, v10

    invoke-virtual {v5, v2}, LL/d;->o(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV/q;

    instance-of v10, v2, LV/k;

    if-eqz v10, :cond_3

    check-cast v2, LV/k;

    iget-object v10, v2, LV/k;->b:LV/q;

    invoke-virtual {v5, v10}, LL/d;->c(Ljava/lang/Object;)V

    iget-object v2, v2, LV/k;->a:LV/q;

    invoke-virtual {v5, v2}, LL/d;->c(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    instance-of v10, v2, LV/o;

    if-eqz v10, :cond_4

    invoke-virtual {v9, v2}, LL/d;->c(Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    if-nez p1, :cond_5

    new-instance p1, Lt/H;

    const/4 v10, 0x1

    invoke-direct {p1, v10, v9}, Lt/H;-><init>(ILL/d;)V

    :cond_5
    move-object v10, p1

    invoke-interface {v2, p1}, LV/q;->b(LD2/c;)Z

    move-object p1, v10

    goto :goto_1

    :cond_6
    iget p1, v9, LL/d;->f:I

    iget-object v2, v6, LJ/t;->e:Ljava/lang/Object;

    move-object v11, v2

    check-cast v11, Lu0/n0;

    const-string v2, "expected prior modifier list to be non-empty"

    iget-object v5, v6, LJ/t;->b:Ljava/lang/Object;

    check-cast v5, Lu0/D;

    if-ne p1, v1, :cond_11

    iget-object p1, v4, LV/p;->i:LV/p;

    move v3, v0

    :goto_2
    if-eqz p1, :cond_b

    if-ge v3, v1, :cond_b

    if-eqz v8, :cond_c

    iget-object v4, v8, LL/d;->d:[Ljava/lang/Object;

    aget-object v4, v4, v3

    check-cast v4, LV/o;

    iget-object v12, v9, LL/d;->d:[Ljava/lang/Object;

    aget-object v12, v12, v3

    check-cast v12, LV/o;

    invoke-static {v4, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_7

    const/4 v13, 0x2

    goto :goto_3

    :cond_7
    invoke-static {v4, v12}, LV/a;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_8

    move v13, v10

    goto :goto_3

    :cond_8
    move v13, v0

    :goto_3
    if-eqz v13, :cond_a

    if-eq v13, v10, :cond_9

    goto :goto_4

    :cond_9
    invoke-static {v4, v12, p1}, LJ/t;->l(LV/o;LV/o;LV/p;)V

    :goto_4
    iget-object p1, p1, LV/p;->i:LV/p;

    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    :cond_a
    iget-object p1, p1, LV/p;->h:LV/p;

    :cond_b
    move-object v4, p1

    goto :goto_5

    :cond_c
    invoke-static {v2}, Ld1/r;->s(Ljava/lang/String;)V

    throw v7

    :goto_5
    if-ge v3, v1, :cond_1a

    if-eqz v8, :cond_10

    if-eqz v4, :cond_f

    iget-object p1, v5, Lu0/D;->E:LV/q;

    if-eqz p1, :cond_d

    move v0, v10

    :cond_d
    xor-int/lit8 v5, v0, 0x1

    move-object v0, v6

    move v1, v3

    move-object v2, v8

    move-object v3, v9

    invoke-virtual/range {v0 .. v5}, LJ/t;->j(ILL/d;LL/d;LV/p;Z)V

    :cond_e
    :goto_6
    move v0, v10

    goto/16 :goto_b

    :cond_f
    const-string p1, "structuralUpdate requires a non-null tail"

    invoke-static {p1}, Ld1/r;->s(Ljava/lang/String;)V

    throw v7

    :cond_10
    invoke-static {v2}, Ld1/r;->s(Ljava/lang/String;)V

    throw v7

    :cond_11
    iget-object v12, v5, Lu0/D;->E:LV/q;

    if-eqz v12, :cond_13

    if-nez v1, :cond_13

    move p1, v0

    :goto_7
    iget v1, v9, LL/d;->f:I

    if-ge p1, v1, :cond_12

    iget-object v1, v9, LL/d;->d:[Ljava/lang/Object;

    aget-object v1, v1, p1

    check-cast v1, LV/o;

    invoke-static {v1, v4}, LJ/t;->b(LV/o;LV/p;)LV/p;

    move-result-object v4

    add-int/lit8 p1, p1, 0x1

    goto :goto_7

    :cond_12
    iget-object p1, v11, LV/p;->h:LV/p;

    :goto_8
    if-eqz p1, :cond_e

    sget-object v1, Lu0/W;->a:Lu0/V;

    if-eq p1, v1, :cond_e

    iget v1, p1, LV/p;->f:I

    or-int/2addr v0, v1

    iput v0, p1, LV/p;->g:I

    iget-object p1, p1, LV/p;->h:LV/p;

    goto :goto_8

    :cond_13
    if-nez p1, :cond_17

    if-eqz v8, :cond_16

    iget-object p1, v4, LV/p;->i:LV/p;

    move v1, v0

    :goto_9
    if-eqz p1, :cond_14

    iget v2, v8, LL/d;->f:I

    if-ge v1, v2, :cond_14

    invoke-static {p1}, LJ/t;->c(LV/p;)LV/p;

    move-result-object p1

    iget-object p1, p1, LV/p;->i:LV/p;

    add-int/lit8 v1, v1, 0x1

    goto :goto_9

    :cond_14
    invoke-virtual {v5}, Lu0/D;->s()Lu0/D;

    move-result-object p1

    if-eqz p1, :cond_15

    iget-object p1, p1, Lu0/D;->y:LJ/t;

    iget-object p1, p1, LJ/t;->c:Ljava/lang/Object;

    check-cast p1, Lu0/t;

    goto :goto_a

    :cond_15
    move-object p1, v7

    :goto_a
    iget-object v1, v6, LJ/t;->c:Ljava/lang/Object;

    check-cast v1, Lu0/t;

    iput-object p1, v1, Lu0/Z;->q:Lu0/Z;

    iput-object v1, v6, LJ/t;->d:Ljava/lang/Object;

    goto :goto_b

    :cond_16
    invoke-static {v2}, Ld1/r;->s(Ljava/lang/String;)V

    throw v7

    :cond_17
    if-nez v8, :cond_18

    new-instance v8, LL/d;

    new-array p1, v3, [LV/o;

    invoke-direct {v8, p1}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_18
    if-eqz v12, :cond_19

    move v0, v10

    :cond_19
    xor-int/lit8 v5, v0, 0x1

    const/4 v1, 0x0

    move-object v0, v6

    move-object v2, v8

    move-object v3, v9

    invoke-virtual/range {v0 .. v5}, LJ/t;->j(ILL/d;LL/d;LV/p;Z)V

    goto :goto_6

    :cond_1a
    :goto_b
    iput-object v9, v6, LJ/t;->g:Ljava/lang/Object;

    if-eqz v8, :cond_1b

    invoke-virtual {v8}, LL/d;->h()V

    goto :goto_c

    :cond_1b
    move-object v8, v7

    :goto_c
    iput-object v8, v6, LJ/t;->h:Ljava/lang/Object;

    sget-object p1, Lu0/W;->a:Lu0/V;

    iget-object v1, p1, LV/p;->i:LV/p;

    if-nez v1, :cond_1c

    goto :goto_d

    :cond_1c
    move-object v11, v1

    :goto_d
    iput-object v7, v11, LV/p;->h:LV/p;

    iput-object v7, p1, LV/p;->i:LV/p;

    const/4 v1, -0x1

    iput v1, p1, LV/p;->g:I

    iput-object v7, p1, LV/p;->k:Lu0/Z;

    if-eq v11, p1, :cond_1f

    iput-object v11, v6, LJ/t;->f:Ljava/lang/Object;

    if-eqz v0, :cond_1d

    invoke-virtual {v6}, LJ/t;->k()V

    :cond_1d
    iget-object p1, p0, Lu0/D;->z:Lu0/K;

    invoke-virtual {p1}, Lu0/K;->h()V

    iget-object p1, p0, Lu0/D;->f:Lu0/D;

    if-nez p1, :cond_1e

    const/16 p1, 0x200

    invoke-virtual {v6, p1}, LJ/t;->f(I)Z

    move-result p1

    if-eqz p1, :cond_1e

    invoke-virtual {p0, p0}, Lu0/D;->V(Lu0/D;)V

    :cond_1e
    return-void

    :cond_1f
    const-string p1, "trimChain did not update the head"

    invoke-static {p1}, Ld1/r;->r(Ljava/lang/String;)V

    throw v7

    :cond_20
    const-string p1, "padChain called on already padded chain"

    invoke-static {p1}, Ld1/r;->r(Ljava/lang/String;)V

    throw v7
.end method

.method public final e(Lv0/t;)V
    .locals 9

    iget-object v0, p0, Lu0/D;->l:Lv0/t;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    const/4 v3, 0x0

    if-eqz v0, :cond_19

    iget-object v0, p0, Lu0/D;->k:Lu0/D;

    if-eqz v0, :cond_4

    iget-object v0, v0, Lu0/D;->l:Lv0/t;

    invoke-static {v0, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_3

    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "Attaching to a different owner("

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, ") than the parent\'s owner("

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lu0/D;->s()Lu0/D;

    move-result-object p1

    if-eqz p1, :cond_2

    iget-object p1, p1, Lu0/D;->l:Lv0/t;

    goto :goto_1

    :cond_2
    move-object p1, v3

    :goto_1
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, "). This tree: "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v1}, Lu0/D;->h(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " Parent tree: "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p0, Lu0/D;->k:Lu0/D;

    if-eqz p1, :cond_3

    invoke-virtual {p1, v1}, Lu0/D;->h(I)Ljava/lang/String;

    move-result-object p1

    goto :goto_2

    :cond_3
    move-object p1, v3

    :goto_2
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ld1/r;->r(Ljava/lang/String;)V

    throw v3

    :cond_4
    :goto_3
    invoke-virtual {p0}, Lu0/D;->s()Lu0/D;

    move-result-object v0

    iget-object v4, p0, Lu0/D;->z:Lu0/K;

    if-nez v0, :cond_5

    iget-object v5, v4, Lu0/K;->r:Lu0/J;

    iput-boolean v2, v5, Lu0/J;->t:Z

    iget-object v5, v4, Lu0/K;->s:Lu0/I;

    if-eqz v5, :cond_5

    iput-boolean v2, v5, Lu0/I;->r:Z

    :cond_5
    iget-object v5, p0, Lu0/D;->y:LJ/t;

    iget-object v6, v5, LJ/t;->d:Ljava/lang/Object;

    check-cast v6, Lu0/Z;

    if-eqz v0, :cond_6

    iget-object v7, v0, Lu0/D;->y:LJ/t;

    iget-object v7, v7, LJ/t;->c:Ljava/lang/Object;

    check-cast v7, Lu0/t;

    goto :goto_4

    :cond_6
    move-object v7, v3

    :goto_4
    iput-object v7, v6, Lu0/Z;->q:Lu0/Z;

    iput-object p1, p0, Lu0/D;->l:Lv0/t;

    if-eqz v0, :cond_7

    iget v6, v0, Lu0/D;->m:I

    goto :goto_5

    :cond_7
    const/4 v6, -0x1

    :goto_5
    add-int/2addr v6, v2

    iput v6, p0, Lu0/D;->m:I

    iget-object v6, p0, Lu0/D;->E:LV/q;

    if-eqz v6, :cond_8

    invoke-virtual {p0, v6}, Lu0/D;->d(LV/q;)V

    :cond_8
    iput-object v3, p0, Lu0/D;->E:LV/q;

    const/16 v3, 0x8

    invoke-virtual {v5, v3}, LJ/t;->f(I)Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-virtual {p0}, Lu0/D;->B()V

    :cond_9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v3, p0, Lu0/D;->k:Lu0/D;

    if-eqz v3, :cond_a

    iget-object v3, v3, Lu0/D;->f:Lu0/D;

    if-nez v3, :cond_b

    :cond_a
    iget-object v3, p0, Lu0/D;->f:Lu0/D;

    :cond_b
    invoke-virtual {p0, v3}, Lu0/D;->V(Lu0/D;)V

    iget-object v3, p0, Lu0/D;->f:Lu0/D;

    if-nez v3, :cond_c

    const/16 v3, 0x200

    invoke-virtual {v5, v3}, LJ/t;->f(I)Z

    move-result v3

    if-eqz v3, :cond_c

    invoke-virtual {p0, p0}, Lu0/D;->V(Lu0/D;)V

    :cond_c
    iget-boolean v3, p0, Lu0/D;->G:Z

    if-nez v3, :cond_d

    iget-object v3, v5, LJ/t;->f:Ljava/lang/Object;

    check-cast v3, LV/p;

    :goto_6
    if-eqz v3, :cond_d

    invoke-virtual {v3}, LV/p;->y0()V

    iget-object v3, v3, LV/p;->i:LV/p;

    goto :goto_6

    :cond_d
    iget-object v3, p0, Lu0/D;->h:LA/A;

    iget-object v3, v3, LA/A;->e:Ljava/lang/Object;

    check-cast v3, LL/d;

    iget v6, v3, LL/d;->f:I

    if-lez v6, :cond_f

    iget-object v3, v3, LL/d;->d:[Ljava/lang/Object;

    move v7, v1

    :cond_e
    aget-object v8, v3, v7

    check-cast v8, Lu0/D;

    invoke-virtual {v8, p1}, Lu0/D;->e(Lv0/t;)V

    add-int/2addr v7, v2

    if-lt v7, v6, :cond_e

    :cond_f
    iget-boolean p1, p0, Lu0/D;->G:Z

    if-nez p1, :cond_10

    invoke-virtual {v5}, LJ/t;->i()V

    :cond_10
    invoke-virtual {p0}, Lu0/D;->A()V

    if-eqz v0, :cond_11

    invoke-virtual {v0}, Lu0/D;->A()V

    :cond_11
    iget-object p1, v5, LJ/t;->d:Ljava/lang/Object;

    check-cast p1, Lu0/Z;

    iget-object v0, v5, LJ/t;->c:Ljava/lang/Object;

    check-cast v0, Lu0/t;

    iget-object v0, v0, Lu0/Z;->p:Lu0/Z;

    :goto_7
    invoke-static {p1, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_13

    if-eqz p1, :cond_13

    iget-object v3, p1, Lu0/Z;->t:LD2/c;

    invoke-virtual {p1, v3, v2}, Lu0/Z;->q1(LD2/c;Z)V

    iget-object v3, p1, Lu0/Z;->G:Lu0/e0;

    if-eqz v3, :cond_12

    invoke-interface {v3}, Lu0/e0;->invalidate()V

    :cond_12
    iget-object p1, p1, Lu0/Z;->p:Lu0/Z;

    goto :goto_7

    :cond_13
    invoke-virtual {v4}, Lu0/K;->h()V

    iget-boolean p1, p0, Lu0/D;->G:Z

    if-nez p1, :cond_18

    iget-object p1, v5, LJ/t;->f:Ljava/lang/Object;

    check-cast p1, LV/p;

    iget v0, p1, LV/p;->g:I

    and-int/lit16 v0, v0, 0x1c00

    if-eqz v0, :cond_18

    :goto_8
    if-eqz p1, :cond_18

    iget v0, p1, LV/p;->f:I

    and-int/lit16 v3, v0, 0x400

    if-eqz v3, :cond_14

    move v3, v2

    goto :goto_9

    :cond_14
    move v3, v1

    :goto_9
    and-int/lit16 v4, v0, 0x800

    if-eqz v4, :cond_15

    move v4, v2

    goto :goto_a

    :cond_15
    move v4, v1

    :goto_a
    or-int/2addr v3, v4

    and-int/lit16 v0, v0, 0x1000

    if-eqz v0, :cond_16

    move v0, v2

    goto :goto_b

    :cond_16
    move v0, v1

    :goto_b
    or-int/2addr v0, v3

    if-eqz v0, :cond_17

    invoke-static {p1}, Lu0/a0;->a(LV/p;)V

    :cond_17
    iget-object p1, p1, LV/p;->i:LV/p;

    goto :goto_8

    :cond_18
    return-void

    :cond_19
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Cannot attach "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " as it already is attached.  Tree: "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v1}, Lu0/D;->h(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ld1/r;->r(Ljava/lang/String;)V

    throw v3
.end method

.method public final f()V
    .locals 6

    iget v0, p0, Lu0/D;->H:I

    iput v0, p0, Lu0/D;->I:I

    const/4 v0, 0x3

    iput v0, p0, Lu0/D;->H:I

    invoke-virtual {p0}, Lu0/D;->v()LL/d;

    move-result-object v1

    iget v2, v1, LL/d;->f:I

    if-lez v2, :cond_2

    iget-object v1, v1, LL/d;->d:[Ljava/lang/Object;

    const/4 v3, 0x0

    :cond_0
    aget-object v4, v1, v3

    check-cast v4, Lu0/D;

    iget v5, v4, Lu0/D;->H:I

    if-eq v5, v0, :cond_1

    invoke-virtual {v4}, Lu0/D;->f()V

    :cond_1
    add-int/lit8 v3, v3, 0x1

    if-lt v3, v2, :cond_0

    :cond_2
    return-void
.end method

.method public final g()V
    .locals 6

    iget v0, p0, Lu0/D;->H:I

    iput v0, p0, Lu0/D;->I:I

    const/4 v0, 0x3

    iput v0, p0, Lu0/D;->H:I

    invoke-virtual {p0}, Lu0/D;->v()LL/d;

    move-result-object v0

    iget v1, v0, LL/d;->f:I

    if-lez v1, :cond_2

    iget-object v0, v0, LL/d;->d:[Ljava/lang/Object;

    const/4 v2, 0x0

    :cond_0
    aget-object v3, v0, v2

    check-cast v3, Lu0/D;

    iget v4, v3, Lu0/D;->H:I

    const/4 v5, 0x2

    if-ne v4, v5, :cond_1

    invoke-virtual {v3}, Lu0/D;->g()V

    :cond_1
    add-int/lit8 v2, v2, 0x1

    if-lt v2, v1, :cond_0

    :cond_2
    return-void
.end method

.method public final h(I)Ljava/lang/String;
    .locals 7

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v2, p1, :cond_0

    const-string v3, "  "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    const-string v2, "|-"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lu0/D;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v2, 0xa

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lu0/D;->v()LL/d;

    move-result-object v2

    iget v3, v2, LL/d;->f:I

    if-lez v3, :cond_2

    iget-object v2, v2, LL/d;->d:[Ljava/lang/Object;

    move v4, v1

    :cond_1
    aget-object v5, v2, v4

    check-cast v5, Lu0/D;

    add-int/lit8 v6, p1, 0x1

    invoke-virtual {v5, v6}, Lu0/D;->h(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v4, v4, 0x1

    if-lt v4, v3, :cond_1

    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    if-nez p1, :cond_3

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result p1

    add-int/lit8 p1, p1, -0x1

    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    const-string p1, "this as java.lang.String\u2026ing(startIndex, endIndex)"

    invoke-static {p1, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_3
    return-object v0
.end method

.method public final i()V
    .locals 10

    iget-object v0, p0, Lu0/D;->l:Lv0/t;

    const/4 v1, 0x0

    const/4 v2, 0x0

    if-nez v0, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "Cannot detach node that is already detached!  Tree: "

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Lu0/D;->s()Lu0/D;

    move-result-object v3

    if-eqz v3, :cond_0

    invoke-virtual {v3, v2}, Lu0/D;->h(I)Ljava/lang/String;

    move-result-object v2

    goto :goto_0

    :cond_0
    move-object v2, v1

    :goto_0
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ld1/r;->s(Ljava/lang/String;)V

    throw v1

    :cond_1
    invoke-virtual {p0}, Lu0/D;->s()Lu0/D;

    move-result-object v3

    iget-object v4, p0, Lu0/D;->z:Lu0/K;

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Lu0/D;->y()V

    invoke-virtual {v3}, Lu0/D;->A()V

    iget-object v3, v4, Lu0/K;->r:Lu0/J;

    const/4 v5, 0x3

    iput v5, v3, Lu0/J;->n:I

    iget-object v3, v4, Lu0/K;->s:Lu0/I;

    if-eqz v3, :cond_2

    iput v5, v3, Lu0/I;->l:I

    :cond_2
    iget-object v3, v4, Lu0/K;->r:Lu0/J;

    iget-object v3, v3, Lu0/J;->v:Lu0/E;

    const/4 v5, 0x1

    iput-boolean v5, v3, Lu0/E;->b:Z

    iput-boolean v2, v3, Lu0/E;->c:Z

    iput-boolean v2, v3, Lu0/E;->d:Z

    iput-boolean v2, v3, Lu0/E;->e:Z

    iput-object v1, v3, Lu0/E;->f:Lu0/a;

    iget-object v3, v4, Lu0/K;->s:Lu0/I;

    if-eqz v3, :cond_3

    iget-object v3, v3, Lu0/I;->s:Lu0/E;

    if-eqz v3, :cond_3

    iput-boolean v5, v3, Lu0/E;->b:Z

    iput-boolean v2, v3, Lu0/E;->c:Z

    iput-boolean v2, v3, Lu0/E;->d:Z

    iput-boolean v2, v3, Lu0/E;->e:Z

    iput-object v1, v3, Lu0/E;->f:Lu0/a;

    :cond_3
    const/16 v3, 0x8

    iget-object v6, p0, Lu0/D;->y:LJ/t;

    invoke-virtual {v6, v3}, LJ/t;->f(I)Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-virtual {p0}, Lu0/D;->B()V

    :cond_4
    iget-object v3, v6, LJ/t;->e:Ljava/lang/Object;

    check-cast v3, Lu0/n0;

    move-object v6, v3

    :goto_1
    if-eqz v6, :cond_6

    iget-boolean v7, v6, LV/p;->p:Z

    if-eqz v7, :cond_5

    invoke-virtual {v6}, LV/p;->F0()V

    :cond_5
    iget-object v6, v6, LV/p;->h:LV/p;

    goto :goto_1

    :cond_6
    iput-boolean v5, p0, Lu0/D;->n:Z

    iget-object v6, p0, Lu0/D;->h:LA/A;

    iget-object v6, v6, LA/A;->e:Ljava/lang/Object;

    check-cast v6, LL/d;

    iget v7, v6, LL/d;->f:I

    if-lez v7, :cond_8

    iget-object v6, v6, LL/d;->d:[Ljava/lang/Object;

    move v8, v2

    :cond_7
    aget-object v9, v6, v8

    check-cast v9, Lu0/D;

    invoke-virtual {v9}, Lu0/D;->i()V

    add-int/2addr v8, v5

    if-lt v8, v7, :cond_7

    :cond_8
    iput-boolean v2, p0, Lu0/D;->n:Z

    :goto_2
    if-eqz v3, :cond_a

    iget-boolean v6, v3, LV/p;->p:Z

    if-eqz v6, :cond_9

    invoke-virtual {v3}, LV/p;->z0()V

    :cond_9
    iget-object v3, v3, LV/p;->h:LV/p;

    goto :goto_2

    :cond_a
    iget-object v3, v0, Lv0/t;->J:Lu0/Q;

    iget-object v6, v3, Lu0/Q;->b:LA/A;

    iget-object v7, v6, LA/A;->e:Ljava/lang/Object;

    check-cast v7, LA/A;

    invoke-virtual {v7, p0}, LA/A;->B(Lu0/D;)Z

    iget-object v6, v6, LA/A;->f:Ljava/lang/Object;

    check-cast v6, LA/A;

    invoke-virtual {v6, p0}, LA/A;->B(Lu0/D;)Z

    iget-object v3, v3, Lu0/Q;->e:LA/A;

    iget-object v3, v3, LA/A;->e:Ljava/lang/Object;

    check-cast v3, LL/d;

    invoke-virtual {v3, p0}, LL/d;->n(Ljava/lang/Object;)Z

    iput-boolean v5, v0, Lv0/t;->B:Z

    iput-object v1, p0, Lu0/D;->l:Lv0/t;

    invoke-virtual {p0, v1}, Lu0/D;->V(Lu0/D;)V

    iput v2, p0, Lu0/D;->m:I

    iget-object v0, v4, Lu0/K;->r:Lu0/J;

    const v1, 0x7fffffff

    iput v1, v0, Lu0/J;->k:I

    iput v1, v0, Lu0/J;->j:I

    iput-boolean v2, v0, Lu0/J;->t:Z

    iget-object v0, v4, Lu0/K;->s:Lu0/I;

    if-eqz v0, :cond_b

    iput v1, v0, Lu0/I;->k:I

    iput v1, v0, Lu0/I;->j:I

    iput-boolean v2, v0, Lu0/I;->r:Z

    :cond_b
    return-void
.end method

.method public final j(Lc0/r;Lf0/b;)V
    .locals 1

    iget-object v0, p0, Lu0/D;->y:LJ/t;

    iget-object v0, v0, LJ/t;->d:Ljava/lang/Object;

    check-cast v0, Lu0/Z;

    invoke-virtual {v0, p1, p2}, Lu0/Z;->N0(Lc0/r;Lf0/b;)V

    return-void
.end method

.method public final k()V
    .locals 3

    iget-object v0, p0, Lu0/D;->f:Lu0/D;

    const/4 v1, 0x0

    const/4 v2, 0x5

    if-eqz v0, :cond_0

    invoke-static {p0, v1, v2}, Lu0/D;->P(Lu0/D;ZI)V

    goto :goto_0

    :cond_0
    invoke-static {p0, v1, v2}, Lu0/D;->R(Lu0/D;ZI)V

    :goto_0
    iget-object v0, p0, Lu0/D;->z:Lu0/K;

    iget-object v0, v0, Lu0/K;->r:Lu0/J;

    iget-boolean v1, v0, Lu0/J;->l:Z

    if-eqz v1, :cond_1

    iget-wide v0, v0, Ls0/Q;->g:J

    new-instance v2, LP0/a;

    invoke-direct {v2, v0, v1}, LP0/a;-><init>(J)V

    goto :goto_1

    :cond_1
    const/4 v2, 0x0

    :goto_1
    if-eqz v2, :cond_2

    iget-object v0, p0, Lu0/D;->l:Lv0/t;

    if-eqz v0, :cond_3

    iget-wide v1, v2, LP0/a;->a:J

    invoke-virtual {v0, p0, v1, v2}, Lv0/t;->u(Lu0/D;J)V

    goto :goto_2

    :cond_2
    iget-object v0, p0, Lu0/D;->l:Lv0/t;

    if-eqz v0, :cond_3

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lv0/t;->t(Z)V

    :cond_3
    :goto_2
    return-void
.end method

.method public final l()Ljava/util/List;
    .locals 10

    iget-object v0, p0, Lu0/D;->z:Lu0/K;

    iget-object v0, v0, Lu0/K;->s:Lu0/I;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v1, v0, Lu0/I;->z:Lu0/K;

    iget-object v2, v1, Lu0/K;->a:Lu0/D;

    invoke-virtual {v2}, Lu0/D;->n()Ljava/util/List;

    iget-boolean v2, v0, Lu0/I;->u:Z

    iget-object v3, v0, Lu0/I;->t:LL/d;

    if-nez v2, :cond_0

    invoke-virtual {v3}, LL/d;->g()Ljava/util/List;

    move-result-object v0

    goto :goto_1

    :cond_0
    iget-object v1, v1, Lu0/K;->a:Lu0/D;

    invoke-virtual {v1}, Lu0/D;->v()LL/d;

    move-result-object v2

    iget v4, v2, LL/d;->f:I

    const/4 v5, 0x0

    if-lez v4, :cond_3

    iget-object v2, v2, LL/d;->d:[Ljava/lang/Object;

    move v6, v5

    :cond_1
    aget-object v7, v2, v6

    check-cast v7, Lu0/D;

    iget v8, v3, LL/d;->f:I

    if-gt v8, v6, :cond_2

    iget-object v7, v7, Lu0/D;->z:Lu0/K;

    iget-object v7, v7, Lu0/K;->s:Lu0/I;

    invoke-static {v7}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v3, v7}, LL/d;->c(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    iget-object v7, v7, Lu0/D;->z:Lu0/K;

    iget-object v7, v7, Lu0/K;->s:Lu0/I;

    invoke-static {v7}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v8, v3, LL/d;->d:[Ljava/lang/Object;

    aget-object v9, v8, v6

    aput-object v7, v8, v6

    :goto_0
    add-int/lit8 v6, v6, 0x1

    if-lt v6, v4, :cond_1

    :cond_3
    invoke-virtual {v1}, Lu0/D;->n()Ljava/util/List;

    move-result-object v1

    check-cast v1, LL/a;

    iget-object v1, v1, LL/a;->d:LL/d;

    iget v1, v1, LL/d;->f:I

    iget v2, v3, LL/d;->f:I

    invoke-virtual {v3, v1, v2}, LL/d;->p(II)V

    iput-boolean v5, v0, Lu0/I;->u:Z

    invoke-virtual {v3}, LL/d;->g()Ljava/util/List;

    move-result-object v0

    :goto_1
    return-object v0
.end method

.method public final m()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lu0/D;->z:Lu0/K;

    iget-object v0, v0, Lu0/K;->r:Lu0/J;

    invoke-virtual {v0}, Lu0/J;->x0()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final n()Ljava/util/List;
    .locals 1

    invoke-virtual {p0}, Lu0/D;->v()LL/d;

    move-result-object v0

    invoke-virtual {v0}, LL/d;->g()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final o()LB0/i;
    .locals 4

    invoke-virtual {p0}, Lu0/D;->D()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-boolean v0, p0, Lu0/D;->G:Z

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, p0, Lu0/D;->y:LJ/t;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, LJ/t;->f(I)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lu0/D;->o:LB0/i;

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    new-instance v0, LE2/w;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, LB0/i;

    invoke-direct {v1}, LB0/i;-><init>()V

    iput-object v1, v0, LE2/w;->d:Ljava/lang/Object;

    invoke-static {p0}, Lu0/G;->a(Lu0/D;)Lu0/f0;

    move-result-object v1

    check-cast v1, Lv0/t;

    invoke-virtual {v1}, Lv0/t;->getSnapshotObserver()Lu0/h0;

    move-result-object v1

    new-instance v2, LC/c0;

    const/4 v3, 0x7

    invoke-direct {v2, p0, v0, v3}, LC/c0;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    iget-object v3, v1, Lu0/h0;->d:Lu0/e;

    invoke-virtual {v1, p0, v3, v2}, Lu0/h0;->a(Lu0/g0;LD2/c;LD2/a;)V

    iget-object v0, v0, LE2/w;->d:Ljava/lang/Object;

    check-cast v0, LB0/i;

    iput-object v0, p0, Lu0/D;->o:LB0/i;

    return-object v0

    :cond_2
    :goto_0
    iget-object v0, p0, Lu0/D;->o:LB0/i;

    return-object v0

    :cond_3
    :goto_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public final p()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lu0/D;->h:LA/A;

    iget-object v0, v0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, LL/d;

    invoke-virtual {v0}, LL/d;->g()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final q()I
    .locals 1

    iget-object v0, p0, Lu0/D;->z:Lu0/K;

    iget-object v0, v0, Lu0/K;->s:Lu0/I;

    if-eqz v0, :cond_0

    iget v0, v0, Lu0/I;->l:I

    if-nez v0, :cond_1

    :cond_0
    const/4 v0, 0x3

    :cond_1
    return v0
.end method

.method public final r()LA/A;
    .locals 2

    iget-object v0, p0, Lu0/D;->s:LA/A;

    if-nez v0, :cond_0

    new-instance v0, LA/A;

    iget-object v1, p0, Lu0/D;->r:Ls0/H;

    invoke-direct {v0, p0, v1}, LA/A;-><init>(Lu0/D;Ls0/H;)V

    iput-object v0, p0, Lu0/D;->s:LA/A;

    :cond_0
    return-object v0
.end method

.method public final s()Lu0/D;
    .locals 3

    iget-object v0, p0, Lu0/D;->k:Lu0/D;

    :goto_0
    if-eqz v0, :cond_0

    iget-boolean v1, v0, Lu0/D;->d:Z

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    iget-object v0, v0, Lu0/D;->k:Lu0/D;

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public final t()I
    .locals 1

    iget-object v0, p0, Lu0/D;->z:Lu0/K;

    iget-object v0, v0, Lu0/K;->r:Lu0/J;

    iget v0, v0, Lu0/J;->k:I

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {p0}, Lv0/K;->u(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " children: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lu0/D;->n()Ljava/util/List;

    move-result-object v1

    check-cast v1, LL/a;

    iget-object v1, v1, LL/a;->d:LL/d;

    iget v1, v1, LL/d;->f:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " measurePolicy: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lu0/D;->r:Ls0/H;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final u()LL/d;
    .locals 3

    iget-boolean v0, p0, Lu0/D;->q:Z

    iget-object v1, p0, Lu0/D;->p:LL/d;

    if-eqz v0, :cond_0

    invoke-virtual {v1}, LL/d;->h()V

    invoke-virtual {p0}, Lu0/D;->v()LL/d;

    move-result-object v0

    iget v2, v1, LL/d;->f:I

    invoke-virtual {v1, v2, v0}, LL/d;->d(ILL/d;)V

    sget-object v0, Lu0/D;->L:LE0/o;

    invoke-virtual {v1, v0}, LL/d;->q(Ljava/util/Comparator;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lu0/D;->q:Z

    :cond_0
    return-object v1
.end method

.method public final v()LL/d;
    .locals 1

    invoke-virtual {p0}, Lu0/D;->Y()V

    iget v0, p0, Lu0/D;->g:I

    if-nez v0, :cond_0

    iget-object v0, p0, Lu0/D;->h:LA/A;

    iget-object v0, v0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, LL/d;

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lu0/D;->i:LL/d;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    :goto_0
    return-object v0
.end method

.method public final w(JLu0/r;ZZ)V
    .locals 10

    iget-object v0, p0, Lu0/D;->y:LJ/t;

    iget-object v1, v0, LJ/t;->d:Ljava/lang/Object;

    check-cast v1, Lu0/Z;

    sget-object v2, Lu0/Z;->H:Lc0/M;

    const/4 v2, 0x1

    invoke-virtual {v1, p1, p2, v2}, Lu0/Z;->S0(JZ)J

    move-result-wide v5

    iget-object p1, v0, LJ/t;->d:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, Lu0/Z;

    sget-object v4, Lu0/Z;->K:Lu0/d;

    move-object v7, p3

    move v8, p4

    move v9, p5

    invoke-virtual/range {v3 .. v9}, Lu0/Z;->Z0(Lu0/d;JLu0/r;ZZ)V

    return-void
.end method

.method public final x(ILu0/D;)V
    .locals 6

    iget-object v0, p2, Lu0/D;->k:Lu0/D;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    const/4 v3, 0x0

    const-string v4, " Other tree: "

    const-string v5, "Cannot insert "

    if-nez v0, :cond_2

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " because it already has a parent. This tree: "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v1}, Lu0/D;->h(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p2, Lu0/D;->k:Lu0/D;

    if-eqz p2, :cond_1

    invoke-virtual {p2, v1}, Lu0/D;->h(I)Ljava/lang/String;

    move-result-object p2

    goto :goto_1

    :cond_1
    move-object p2, v3

    :goto_1
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ld1/r;->r(Ljava/lang/String;)V

    throw v3

    :cond_2
    iget-object v0, p2, Lu0/D;->l:Lv0/t;

    if-nez v0, :cond_6

    iput-object p0, p2, Lu0/D;->k:Lu0/D;

    iget-object v0, p0, Lu0/D;->h:LA/A;

    iget-object v1, v0, LA/A;->e:Ljava/lang/Object;

    check-cast v1, LL/d;

    invoke-virtual {v1, p1, p2}, LL/d;->a(ILjava/lang/Object;)V

    iget-object p1, v0, LA/A;->f:Ljava/lang/Object;

    check-cast p1, Lp/K;

    invoke-virtual {p1}, Lp/K;->a()Ljava/lang/Object;

    invoke-virtual {p0}, Lu0/D;->K()V

    iget-boolean p1, p2, Lu0/D;->d:Z

    if-eqz p1, :cond_3

    iget p1, p0, Lu0/D;->g:I

    add-int/2addr p1, v2

    iput p1, p0, Lu0/D;->g:I

    :cond_3
    invoke-virtual {p0}, Lu0/D;->C()V

    iget-object p1, p0, Lu0/D;->l:Lv0/t;

    if-eqz p1, :cond_4

    invoke-virtual {p2, p1}, Lu0/D;->e(Lv0/t;)V

    :cond_4
    iget-object p1, p2, Lu0/D;->z:Lu0/K;

    iget p1, p1, Lu0/K;->n:I

    if-lez p1, :cond_5

    iget-object p1, p0, Lu0/D;->z:Lu0/K;

    iget p2, p1, Lu0/K;->n:I

    add-int/2addr p2, v2

    invoke-virtual {p1, p2}, Lu0/K;->b(I)V

    :cond_5
    return-void

    :cond_6
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " because it already has an owner. This tree: "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v1}, Lu0/D;->h(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v1}, Lu0/D;->h(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ld1/r;->r(Ljava/lang/String;)V

    throw v3
.end method

.method public final y()V
    .locals 4

    iget-boolean v0, p0, Lu0/D;->C:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    iget-object v0, p0, Lu0/D;->y:LJ/t;

    iget-object v2, v0, LJ/t;->c:Ljava/lang/Object;

    check-cast v2, Lu0/t;

    iget-object v0, v0, LJ/t;->d:Ljava/lang/Object;

    check-cast v0, Lu0/Z;

    iget-object v0, v0, Lu0/Z;->q:Lu0/Z;

    iput-object v1, p0, Lu0/D;->B:Lu0/Z;

    :goto_0
    invoke-static {v2, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    if-eqz v2, :cond_0

    iget-object v3, v2, Lu0/Z;->G:Lu0/e0;

    goto :goto_1

    :cond_0
    move-object v3, v1

    :goto_1
    if-eqz v3, :cond_1

    iput-object v2, p0, Lu0/D;->B:Lu0/Z;

    goto :goto_2

    :cond_1
    if-eqz v2, :cond_2

    iget-object v2, v2, Lu0/Z;->q:Lu0/Z;

    goto :goto_0

    :cond_2
    move-object v2, v1

    goto :goto_0

    :cond_3
    :goto_2
    iget-object v0, p0, Lu0/D;->B:Lu0/Z;

    if-eqz v0, :cond_5

    iget-object v2, v0, Lu0/Z;->G:Lu0/e0;

    if-eqz v2, :cond_4

    goto :goto_3

    :cond_4
    const-string v0, "layer was not set"

    invoke-static {v0}, Ld1/r;->s(Ljava/lang/String;)V

    throw v1

    :cond_5
    :goto_3
    if-eqz v0, :cond_6

    invoke-virtual {v0}, Lu0/Z;->b1()V

    goto :goto_4

    :cond_6
    invoke-virtual {p0}, Lu0/D;->s()Lu0/D;

    move-result-object v0

    if-eqz v0, :cond_7

    invoke-virtual {v0}, Lu0/D;->y()V

    :cond_7
    :goto_4
    return-void
.end method

.method public final z()V
    .locals 4

    iget-object v0, p0, Lu0/D;->y:LJ/t;

    iget-object v1, v0, LJ/t;->d:Ljava/lang/Object;

    check-cast v1, Lu0/Z;

    iget-object v2, v0, LJ/t;->c:Ljava/lang/Object;

    check-cast v2, Lu0/t;

    :goto_0
    if-eq v1, v2, :cond_1

    const-string v3, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator"

    invoke-static {v3, v1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v1, Lu0/y;

    iget-object v3, v1, Lu0/Z;->G:Lu0/e0;

    if-eqz v3, :cond_0

    invoke-interface {v3}, Lu0/e0;->invalidate()V

    :cond_0
    iget-object v1, v1, Lu0/Z;->p:Lu0/Z;

    goto :goto_0

    :cond_1
    iget-object v0, v0, LJ/t;->c:Ljava/lang/Object;

    check-cast v0, Lu0/t;

    iget-object v0, v0, Lu0/Z;->G:Lu0/e0;

    if-eqz v0, :cond_2

    invoke-interface {v0}, Lu0/e0;->invalidate()V

    :cond_2
    return-void
.end method
