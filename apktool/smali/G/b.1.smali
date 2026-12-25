.class public final LG/b;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:Z

.field public final synthetic f:LD2/a;

.field public final synthetic g:LV/q;

.field public final synthetic h:J

.field public final synthetic i:Lp/C0;

.field public final synthetic j:LS0/x;

.field public final synthetic k:Lc0/P;

.field public final synthetic l:J

.field public final synthetic m:F

.field public final synthetic n:F

.field public final synthetic o:LR/a;

.field public final synthetic p:I

.field public final synthetic q:I


# direct methods
.method public constructor <init>(ZLD2/a;LV/q;JLp/C0;LS0/x;Lc0/P;JFFLR/a;II)V
    .locals 0

    iput-boolean p1, p0, LG/b;->e:Z

    iput-object p2, p0, LG/b;->f:LD2/a;

    iput-object p3, p0, LG/b;->g:LV/q;

    iput-wide p4, p0, LG/b;->h:J

    iput-object p6, p0, LG/b;->i:Lp/C0;

    iput-object p7, p0, LG/b;->j:LS0/x;

    iput-object p8, p0, LG/b;->k:Lc0/P;

    iput-wide p9, p0, LG/b;->l:J

    iput p11, p0, LG/b;->m:F

    iput p12, p0, LG/b;->n:F

    iput-object p13, p0, LG/b;->o:LR/a;

    iput p14, p0, LG/b;->p:I

    iput p15, p0, LG/b;->q:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v14, p1

    check-cast v14, LJ/p;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    iget v1, v0, LG/b;->p:I

    or-int/lit8 v1, v1, 0x1

    invoke-static {v1}, LJ/d;->Z(I)I

    move-result v15

    iget v1, v0, LG/b;->q:I

    invoke-static {v1}, LJ/d;->Z(I)I

    move-result v16

    iget-object v13, v0, LG/b;->o:LR/a;

    iget v11, v0, LG/b;->m:F

    iget v12, v0, LG/b;->n:F

    iget-boolean v1, v0, LG/b;->e:Z

    iget-object v2, v0, LG/b;->f:LD2/a;

    iget-object v3, v0, LG/b;->g:LV/q;

    iget-wide v4, v0, LG/b;->h:J

    iget-object v6, v0, LG/b;->i:Lp/C0;

    iget-object v7, v0, LG/b;->j:LS0/x;

    iget-object v8, v0, LG/b;->k:Lc0/P;

    iget-wide v9, v0, LG/b;->l:J

    invoke-static/range {v1 .. v16}, LG/e;->a(ZLD2/a;LV/q;JLp/C0;LS0/x;Lc0/P;JFFLR/a;LJ/p;II)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
