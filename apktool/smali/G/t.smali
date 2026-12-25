.class public final LG/t;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:Z

.field public final synthetic f:Lo/M;

.field public final synthetic g:LJ/c0;

.field public final synthetic h:Lo/d0;

.field public final synthetic i:Lo/d0;


# direct methods
.method public constructor <init>(ZLo/M;LJ/c0;Lo/d0;Lo/d0;)V
    .locals 0

    iput-boolean p1, p0, LG/t;->e:Z

    iput-object p2, p0, LG/t;->f:Lo/M;

    iput-object p3, p0, LG/t;->g:LJ/c0;

    iput-object p4, p0, LG/t;->h:Lo/d0;

    iput-object p5, p0, LG/t;->i:Lo/d0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    check-cast p1, Lc0/M;

    iget-object v0, p0, LG/t;->f:Lo/M;

    const v1, 0x3f4ccccd    # 0.8f

    iget-object v2, p0, LG/t;->h:Lo/d0;

    const/high16 v3, 0x3f800000    # 1.0f

    iget-object v0, v0, Lo/M;->c:LJ/j0;

    iget-boolean v4, p0, LG/t;->e:Z

    if-nez v4, :cond_0

    iget-object v5, v2, Lo/d0;->k:LJ/j0;

    invoke-virtual {v5}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    if-eqz v5, :cond_1

    move v5, v3

    goto :goto_0

    :cond_1
    move v5, v1

    :goto_0
    invoke-virtual {p1, v5}, Lc0/M;->j(F)V

    if-nez v4, :cond_2

    iget-object v1, v2, Lo/d0;->k:LJ/j0;

    invoke-virtual {v1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    goto :goto_1

    :cond_2
    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_3

    move v1, v3

    :cond_3
    :goto_1
    invoke-virtual {p1, v1}, Lc0/M;->k(F)V

    if-nez v4, :cond_4

    iget-object v0, p0, LG/t;->i:Lo/d0;

    iget-object v0, v0, Lo/d0;->k:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v3

    goto :goto_2

    :cond_4
    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_5

    goto :goto_2

    :cond_5
    const/4 v3, 0x0

    :goto_2
    invoke-virtual {p1, v3}, Lc0/M;->c(F)V

    iget-object v0, p0, LG/t;->g:LJ/c0;

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc0/U;

    iget-wide v0, v0, Lc0/U;->a:J

    invoke-virtual {p1, v0, v1}, Lc0/M;->z(J)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
