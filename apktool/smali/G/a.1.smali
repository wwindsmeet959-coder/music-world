.class public final LG/a;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:LV/q;

.field public final synthetic f:Lo/M;

.field public final synthetic g:LJ/c0;

.field public final synthetic h:Lp/C0;

.field public final synthetic i:Lc0/P;

.field public final synthetic j:J

.field public final synthetic k:F

.field public final synthetic l:F

.field public final synthetic m:LR/a;


# direct methods
.method public constructor <init>(LV/q;Lo/M;LJ/c0;Lp/C0;Lc0/P;JFFLR/a;)V
    .locals 0

    iput-object p1, p0, LG/a;->e:LV/q;

    iput-object p2, p0, LG/a;->f:Lo/M;

    iput-object p3, p0, LG/a;->g:LJ/c0;

    iput-object p4, p0, LG/a;->h:Lp/C0;

    iput-object p5, p0, LG/a;->i:Lc0/P;

    iput-wide p6, p0, LG/a;->j:J

    iput p8, p0, LG/a;->k:F

    iput p9, p0, LG/a;->l:F

    iput-object p10, p0, LG/a;->m:LR/a;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    move-object v10, p1

    check-cast v10, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p1

    and-int/lit8 p1, p1, 0x3

    const/4 p2, 0x2

    if-ne p1, p2, :cond_1

    invoke-virtual {v10}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v10}, LJ/p;->Q()V

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v1, p0, LG/a;->f:Lo/M;

    iget-object v9, p0, LG/a;->m:LR/a;

    const/16 v11, 0x180

    iget-object v0, p0, LG/a;->e:LV/q;

    iget-object v2, p0, LG/a;->g:LJ/c0;

    iget-object v3, p0, LG/a;->h:Lp/C0;

    iget-object v4, p0, LG/a;->i:Lc0/P;

    iget-wide v5, p0, LG/a;->j:J

    iget v7, p0, LG/a;->k:F

    iget v8, p0, LG/a;->l:F

    invoke-static/range {v0 .. v11}, LG/y;->a(LV/q;Lo/M;LJ/c0;Lp/C0;Lc0/P;JFFLR/a;LJ/p;I)V

    :goto_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
