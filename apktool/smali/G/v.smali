.class public final LG/v;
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

.field public final synthetic n:I


# direct methods
.method public constructor <init>(LV/q;Lo/M;LJ/c0;Lp/C0;Lc0/P;JFFLR/a;I)V
    .locals 0

    iput-object p1, p0, LG/v;->e:LV/q;

    iput-object p2, p0, LG/v;->f:Lo/M;

    iput-object p3, p0, LG/v;->g:LJ/c0;

    iput-object p4, p0, LG/v;->h:Lp/C0;

    iput-object p5, p0, LG/v;->i:Lc0/P;

    iput-wide p6, p0, LG/v;->j:J

    iput p8, p0, LG/v;->k:F

    iput p9, p0, LG/v;->l:F

    iput-object p10, p0, LG/v;->m:LR/a;

    iput p11, p0, LG/v;->n:I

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

    iget p1, p0, LG/v;->n:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v11

    iget-object v9, p0, LG/v;->m:LR/a;

    iget-object v1, p0, LG/v;->f:Lo/M;

    iget v7, p0, LG/v;->k:F

    iget v8, p0, LG/v;->l:F

    iget-object v0, p0, LG/v;->e:LV/q;

    iget-object v2, p0, LG/v;->g:LJ/c0;

    iget-object v3, p0, LG/v;->h:Lp/C0;

    iget-object v4, p0, LG/v;->i:Lc0/P;

    iget-wide v5, p0, LG/v;->j:J

    invoke-static/range {v0 .. v11}, LG/y;->a(LV/q;Lo/M;LJ/c0;Lp/C0;Lc0/P;JFFLR/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
