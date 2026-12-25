.class public final Ly/a;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:J

.field public final synthetic f:LV/q;


# direct methods
.method public constructor <init>(JLV/q;)V
    .locals 0

    iput-wide p1, p0, Ly/a;->e:J

    iput-object p3, p0, Ly/a;->f:LV/q;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    invoke-virtual {p1}, LJ/p;->C()Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LJ/p;->Q()V

    goto/16 :goto_2

    :cond_1
    :goto_0
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    iget-wide v2, p0, Ly/a;->e:J

    cmp-long p2, v2, v0

    const/4 v0, 0x0

    if-eqz p2, :cond_5

    const p2, 0x6d028268

    invoke-virtual {p1, p2}, LJ/p;->V(I)V

    const/16 p2, 0x20

    shr-long v4, v2, p2

    long-to-int p2, v4

    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v5

    const-wide v6, 0xffffffffL

    and-long v1, v2, v6

    long-to-int p2, v1

    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    iget-object v4, p0, Ly/a;->f:LV/q;

    const/16 v9, 0xc

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-static/range {v4 .. v9}, Landroidx/compose/foundation/layout/a;->s(LV/q;FFFFI)LV/q;

    move-result-object p2

    sget-object v1, LV/b;->e:LV/i;

    invoke-static {v1, v0}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v1

    iget v2, p1, LJ/p;->P:I

    invoke-virtual {p1}, LJ/p;->n()LJ/n0;

    move-result-object v3

    invoke-static {p1, p2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object p2

    sget-object v4, Lu0/k;->c:Lu0/j;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, Lu0/j;->b:Lu0/i;

    invoke-virtual {p1}, LJ/p;->Z()V

    iget-boolean v5, p1, LJ/p;->O:Z

    if-eqz v5, :cond_2

    invoke-virtual {p1, v4}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {p1}, LJ/p;->i0()V

    :goto_1
    sget-object v4, Lu0/j;->f:Lu0/h;

    invoke-static {v4, p1, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, p1, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->g:Lu0/h;

    iget-boolean v3, p1, LJ/p;->O:Z

    if-nez v3, :cond_3

    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v3, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    :cond_3
    invoke-static {v2, p1, v2, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v1, Lu0/j;->d:Lu0/h;

    invoke-static {v1, p1, p2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 p2, 0x0

    const/4 v1, 0x1

    invoke-static {v0, v1, p1, p2}, Ly/f;->b(IILJ/p;LV/q;)V

    invoke-virtual {p1, v1}, LJ/p;->q(Z)V

    invoke-virtual {p1, v0}, LJ/p;->q(Z)V

    goto :goto_2

    :cond_5
    const p2, 0x6d07a484

    invoke-virtual {p1, p2}, LJ/p;->V(I)V

    iget-object p2, p0, Ly/a;->f:LV/q;

    invoke-static {v0, v0, p1, p2}, Ly/f;->b(IILJ/p;LV/q;)V

    invoke-virtual {p1, v0}, LJ/p;->q(Z)V

    :goto_2
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
