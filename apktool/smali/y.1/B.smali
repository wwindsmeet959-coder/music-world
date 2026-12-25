.class public final Ly/B;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:Lw/c;

.field public final synthetic f:LJ0/w;

.field public final synthetic g:Ly/b0;

.field public final synthetic h:Ly/D0;

.field public final synthetic i:Ly/J0;


# direct methods
.method public constructor <init>(Lw/c;LJ0/w;Ly/b0;Ly/D0;Ly/J0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Ly/B;->e:Lw/c;

    iput-object p2, p0, Ly/B;->f:LJ0/w;

    iput-object p3, p0, Ly/B;->g:Ly/b0;

    iput-object p4, p0, Ly/B;->h:Ly/D0;

    iput-object p5, p0, Ly/B;->i:Ly/J0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 7

    new-instance p1, Ly/B;

    iget-object v4, p0, Ly/B;->h:Ly/D0;

    iget-object v5, p0, Ly/B;->i:Ly/J0;

    iget-object v1, p0, Ly/B;->e:Lw/c;

    iget-object v2, p0, Ly/B;->f:LJ0/w;

    iget-object v3, p0, Ly/B;->g:Ly/b0;

    move-object v0, p1

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, Ly/B;-><init>(Lw/c;LJ0/w;Ly/b0;Ly/D0;Ly/J0;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Ly/B;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Ly/B;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Ly/B;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Ly/B;->d:I

    sget-object v2, Lq2/y;->a:Lq2/y;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Ly/B;->g:Ly/b0;

    iget-object p1, p1, Ly/b0;->a:Ly/l0;

    iget-object v1, p0, Ly/B;->h:Ly/D0;

    iget-object v1, v1, Ly/D0;->a:LD0/G;

    iput v3, p0, Ly/B;->d:I

    iget-object v4, p0, Ly/B;->f:LJ0/w;

    iget-wide v4, v4, LJ0/w;->b:J

    invoke-static {v4, v5}, LD0/I;->d(J)I

    move-result v4

    iget-object v5, p0, Ly/B;->i:Ly/J0;

    invoke-virtual {v5, v4}, Ly/J0;->a(I)I

    iget-object v5, v1, LD0/G;->a:LD0/F;

    iget-object v5, v5, LD0/F;->a:LD0/g;

    iget-object v5, v5, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-ge v4, v5, :cond_2

    invoke-virtual {v1, v4}, LD0/G;->b(I)Lb0/d;

    move-result-object p1

    goto :goto_0

    :cond_2
    if-eqz v4, :cond_3

    sub-int/2addr v4, v3

    invoke-virtual {v1, v4}, LD0/G;->b(I)Lb0/d;

    move-result-object p1

    goto :goto_0

    :cond_3
    iget-object v1, p1, Ly/l0;->g:LP0/b;

    iget-object v3, p1, Ly/l0;->h:LI0/k;

    iget-object p1, p1, Ly/l0;->b:LD0/J;

    invoke-static {p1, v1, v3}, Ly/q0;->b(LD0/J;LP0/b;LI0/k;)J

    move-result-wide v3

    new-instance p1, Lb0/d;

    const-wide v5, 0xffffffffL

    and-long/2addr v3, v5

    long-to-int v1, v3

    int-to-float v1, v1

    const/4 v3, 0x0

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-direct {p1, v3, v3, v4, v1}, Lb0/d;-><init>(FFFF)V

    :goto_0
    iget-object v1, p0, Ly/B;->e:Lw/c;

    invoke-virtual {v1, p1, p0}, Lw/c;->a(Lb0/d;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    goto :goto_1

    :cond_4
    move-object p1, v2

    :goto_1
    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    :goto_2
    return-object v2
.end method
