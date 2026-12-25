.class public final Lh1/O;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:LE2/u;

.field public e:I

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LE2/u;

.field public final synthetic h:Lh1/P;

.field public final synthetic i:Ljava/lang/Object;

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(LE2/u;Lh1/P;Ljava/lang/Object;ZLu2/d;)V
    .locals 0

    iput-object p1, p0, Lh1/O;->g:LE2/u;

    iput-object p2, p0, Lh1/O;->h:Lh1/P;

    iput-object p3, p0, Lh1/O;->i:Ljava/lang/Object;

    iput-boolean p4, p0, Lh1/O;->j:Z

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 7

    new-instance v6, Lh1/O;

    iget-object v1, p0, Lh1/O;->g:LE2/u;

    iget-object v2, p0, Lh1/O;->h:Lh1/P;

    iget-object v3, p0, Lh1/O;->i:Ljava/lang/Object;

    iget-boolean v4, p0, Lh1/O;->j:Z

    move-object v0, v6

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lh1/O;-><init>(LE2/u;Lh1/P;Ljava/lang/Object;ZLu2/d;)V

    iput-object p1, v6, Lh1/O;->f:Ljava/lang/Object;

    return-object v6
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lj1/k;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lh1/O;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lh1/O;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lh1/O;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lh1/O;->e:I

    iget-object v2, p0, Lh1/O;->g:LE2/u;

    iget-object v3, p0, Lh1/O;->i:Ljava/lang/Object;

    iget-object v4, p0, Lh1/O;->h:Lh1/P;

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v6, :cond_1

    if-ne v1, v5, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Lh1/O;->d:LE2/u;

    iget-object v6, p0, Lh1/O;->f:Ljava/lang/Object;

    check-cast v6, Lj1/k;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lh1/O;->f:Ljava/lang/Object;

    check-cast p1, Lj1/k;

    invoke-virtual {v4}, Lh1/P;->f()Lh1/Z;

    move-result-object v1

    iput-object p1, p0, Lh1/O;->f:Ljava/lang/Object;

    iput-object v2, p0, Lh1/O;->d:LE2/u;

    iput v6, p0, Lh1/O;->e:I

    iget-object v1, v1, Lh1/Z;->b:LA/G;

    iget-object v1, v1, LA/G;->e:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    move-result v1

    new-instance v6, Ljava/lang/Integer;

    invoke-direct {v6, v1}, Ljava/lang/Integer;-><init>(I)V

    if-ne v6, v0, :cond_3

    return-object v0

    :cond_3
    move-object v1, v2

    move-object v7, v6

    move-object v6, p1

    move-object p1, v7

    :goto_0
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    iput p1, v1, LE2/u;->d:I

    const/4 p1, 0x0

    iput-object p1, p0, Lh1/O;->f:Ljava/lang/Object;

    iput-object p1, p0, Lh1/O;->d:LE2/u;

    iput v5, p0, Lh1/O;->e:I

    invoke-virtual {v6, v3, p0}, Lj1/k;->b(Ljava/lang/Object;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_1
    iget-boolean p1, p0, Lh1/O;->j:Z

    if-eqz p1, :cond_6

    iget-object p1, v4, Lh1/P;->g:LG1/q;

    new-instance v0, Lh1/c;

    if-eqz v3, :cond_5

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v1

    goto :goto_2

    :cond_5
    const/4 v1, 0x0

    :goto_2
    iget v2, v2, LE2/u;->d:I

    invoke-direct {v0, v3, v1, v2}, Lh1/c;-><init>(Ljava/lang/Object;II)V

    invoke-virtual {p1, v0}, LG1/q;->b(Lh1/a0;)V

    :cond_6
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
