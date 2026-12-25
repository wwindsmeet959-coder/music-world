.class public final LG/x;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:LD2/e;

.field public final synthetic f:LG/s;

.field public final synthetic g:Z

.field public final synthetic h:LD2/e;

.field public final synthetic i:LR/a;


# direct methods
.method public constructor <init>(LD2/e;LG/s;ZLD2/e;LR/a;)V
    .locals 0

    iput-object p1, p0, LG/x;->e:LD2/e;

    iput-object p2, p0, LG/x;->f:LG/s;

    iput-boolean p3, p0, LG/x;->g:Z

    iput-object p4, p0, LG/x;->h:LD2/e;

    iput-object p5, p0, LG/x;->i:LR/a;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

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

    goto/16 :goto_4

    :cond_1
    :goto_0
    const p2, 0x4b618bb8    # 1.4781368E7f

    invoke-virtual {p1, p2}, LJ/p;->V(I)V

    const/16 p2, 0x38

    iget-boolean v0, p0, LG/x;->g:Z

    iget-object v1, p0, LG/x;->f:LG/s;

    iget-object v2, p0, LG/x;->e:LD2/e;

    if-eqz v2, :cond_3

    sget-object v3, LG/j;->a:LJ/z;

    if-eqz v0, :cond_2

    iget-wide v4, v1, LG/s;->b:J

    goto :goto_1

    :cond_2
    iget-wide v4, v1, LG/s;->e:J

    :goto_1
    new-instance v6, Lc0/u;

    invoke-direct {v6, v4, v5}, Lc0/u;-><init>(J)V

    invoke-virtual {v3, v6}, LJ/z;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v3

    new-instance v4, LG/w;

    const/4 v5, 0x0

    invoke-direct {v4, v2, v5}, LG/w;-><init>(LD2/e;I)V

    const v5, 0x79540fc7

    invoke-static {v5, v4, p1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v4

    invoke-static {v3, v4, p1, p2}, LJ/d;->a(LJ/q0;LR/a;LJ/p;I)V

    :cond_3
    const/4 v3, 0x0

    invoke-virtual {p1, v3}, LJ/p;->q(Z)V

    sget-object v3, LG/j;->a:LJ/z;

    if-eqz v0, :cond_4

    iget-wide v4, v1, LG/s;->a:J

    goto :goto_2

    :cond_4
    iget-wide v4, v1, LG/s;->d:J

    :goto_2
    new-instance v6, Lc0/u;

    invoke-direct {v6, v4, v5}, Lc0/u;-><init>(J)V

    invoke-virtual {v3, v6}, LJ/z;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v4

    new-instance v5, LG/u;

    iget-object v6, p0, LG/x;->i:LR/a;

    iget-object v7, p0, LG/x;->h:LD2/e;

    const/4 v8, 0x1

    invoke-direct {v5, v2, v7, v6, v8}, LG/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    const v2, -0x670cd454

    invoke-static {v2, v5, p1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v2

    invoke-static {v4, v2, p1, p2}, LJ/d;->a(LJ/q0;LR/a;LJ/p;I)V

    if-eqz v7, :cond_6

    if-eqz v0, :cond_5

    iget-wide v0, v1, LG/s;->c:J

    goto :goto_3

    :cond_5
    iget-wide v0, v1, LG/s;->f:J

    :goto_3
    new-instance v2, Lc0/u;

    invoke-direct {v2, v0, v1}, Lc0/u;-><init>(J)V

    invoke-virtual {v3, v2}, LJ/z;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v0

    new-instance v1, LG/w;

    const/4 v2, 0x1

    invoke-direct {v1, v7, v2}, LG/w;-><init>(LD2/e;I)V

    const v2, 0x2296dbfe

    invoke-static {v2, v1, p1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v1

    invoke-static {v0, v1, p1, p2}, LJ/d;->a(LJ/q0;LR/a;LJ/p;I)V

    :cond_6
    :goto_4
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
