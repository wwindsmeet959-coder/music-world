.class public final Ly/y;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:LD2/f;

.field public final synthetic f:Ly/b0;

.field public final synthetic g:LD0/J;

.field public final synthetic h:I

.field public final synthetic i:I

.field public final synthetic j:Ly/B0;

.field public final synthetic k:LJ0/w;

.field public final synthetic l:LC/r;

.field public final synthetic m:LV/q;

.field public final synthetic n:LV/q;

.field public final synthetic o:LV/q;

.field public final synthetic p:LV/q;

.field public final synthetic q:Lw/c;

.field public final synthetic r:LC/X;

.field public final synthetic s:Z

.field public final synthetic t:Z

.field public final synthetic u:LD2/c;

.field public final synthetic v:Ly/J0;

.field public final synthetic w:LP0/b;


# direct methods
.method public constructor <init>(LD2/f;Ly/b0;LD0/J;IILy/B0;LJ0/w;LC/r;LV/q;LV/q;LV/q;LV/q;Lw/c;LC/X;ZZLD2/c;Ly/J0;LP0/b;)V
    .locals 2

    move-object v0, p0

    move-object v1, p1

    iput-object v1, v0, Ly/y;->e:LD2/f;

    move-object v1, p2

    iput-object v1, v0, Ly/y;->f:Ly/b0;

    move-object v1, p3

    iput-object v1, v0, Ly/y;->g:LD0/J;

    move v1, p4

    iput v1, v0, Ly/y;->h:I

    move v1, p5

    iput v1, v0, Ly/y;->i:I

    move-object v1, p6

    iput-object v1, v0, Ly/y;->j:Ly/B0;

    move-object v1, p7

    iput-object v1, v0, Ly/y;->k:LJ0/w;

    move-object v1, p8

    iput-object v1, v0, Ly/y;->l:LC/r;

    move-object v1, p9

    iput-object v1, v0, Ly/y;->m:LV/q;

    move-object v1, p10

    iput-object v1, v0, Ly/y;->n:LV/q;

    move-object v1, p11

    iput-object v1, v0, Ly/y;->o:LV/q;

    move-object v1, p12

    iput-object v1, v0, Ly/y;->p:LV/q;

    move-object v1, p13

    iput-object v1, v0, Ly/y;->q:Lw/c;

    move-object/from16 v1, p14

    iput-object v1, v0, Ly/y;->r:LC/X;

    move/from16 v1, p15

    iput-boolean v1, v0, Ly/y;->s:Z

    move/from16 v1, p16

    iput-boolean v1, v0, Ly/y;->t:Z

    move-object/from16 v1, p17

    iput-object v1, v0, Ly/y;->u:LD2/c;

    move-object/from16 v1, p18

    iput-object v1, v0, Ly/y;->v:Ly/J0;

    move-object/from16 v1, p19

    iput-object v1, v0, Ly/y;->w:LP0/b;

    const/4 v1, 0x2

    invoke-direct {p0, v1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, LJ/p;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    and-int/lit8 v2, v2, 0x3

    const/4 v3, 0x2

    if-ne v2, v3, :cond_1

    invoke-virtual {v1}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, LJ/p;->Q()V

    goto :goto_1

    :cond_1
    :goto_0
    new-instance v2, Ly/x;

    move-object v3, v2

    iget-object v4, v0, Ly/y;->f:Ly/b0;

    iget-object v9, v0, Ly/y;->k:LJ0/w;

    iget-object v5, v0, Ly/y;->r:LC/X;

    move-object/from16 v16, v5

    iget-object v5, v0, Ly/y;->v:Ly/J0;

    move-object/from16 v20, v5

    iget-object v5, v0, Ly/y;->w:LP0/b;

    move-object/from16 v21, v5

    iget-object v5, v0, Ly/y;->g:LD0/J;

    iget v6, v0, Ly/y;->h:I

    iget v7, v0, Ly/y;->i:I

    iget-object v8, v0, Ly/y;->j:Ly/B0;

    iget-object v10, v0, Ly/y;->l:LC/r;

    iget-object v11, v0, Ly/y;->m:LV/q;

    iget-object v12, v0, Ly/y;->n:LV/q;

    iget-object v13, v0, Ly/y;->o:LV/q;

    iget-object v14, v0, Ly/y;->p:LV/q;

    iget-object v15, v0, Ly/y;->q:Lw/c;

    move-object/from16 p1, v1

    iget-boolean v1, v0, Ly/y;->s:Z

    move/from16 v17, v1

    iget-boolean v1, v0, Ly/y;->t:Z

    move/from16 v18, v1

    iget-object v1, v0, Ly/y;->u:LD2/c;

    move-object/from16 v19, v1

    invoke-direct/range {v3 .. v21}, Ly/x;-><init>(Ly/b0;LD0/J;IILy/B0;LJ0/w;LC/r;LV/q;LV/q;LV/q;LV/q;Lw/c;LC/X;ZZLD2/c;Ly/J0;LP0/b;)V

    const v1, 0x7925855b

    move-object/from16 v3, p1

    invoke-static {v1, v2, v3}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v1

    const/4 v2, 0x6

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget-object v4, v0, Ly/y;->e:LD2/f;

    invoke-interface {v4, v1, v3, v2}, LD2/f;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_1
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
