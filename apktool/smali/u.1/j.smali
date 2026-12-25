.class public final Lu/j;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:LV/q;

.field public final synthetic f:Lu/w;

.field public final synthetic g:Lt/Z;

.field public final synthetic h:Z

.field public final synthetic i:Z

.field public final synthetic j:Lr/m;

.field public final synthetic k:Z

.field public final synthetic l:I

.field public final synthetic m:LV/c;

.field public final synthetic n:Lt/g;

.field public final synthetic o:LV/h;

.field public final synthetic p:Lt/e;

.field public final synthetic q:LD2/c;

.field public final synthetic r:I

.field public final synthetic s:I

.field public final synthetic t:I


# direct methods
.method public constructor <init>(LV/q;Lu/w;Lt/Z;ZZLr/m;ZILV/c;Lt/g;LV/h;Lt/e;LD2/c;III)V
    .locals 2

    move-object v0, p0

    move-object v1, p1

    iput-object v1, v0, Lu/j;->e:LV/q;

    move-object v1, p2

    iput-object v1, v0, Lu/j;->f:Lu/w;

    move-object v1, p3

    iput-object v1, v0, Lu/j;->g:Lt/Z;

    move v1, p4

    iput-boolean v1, v0, Lu/j;->h:Z

    move v1, p5

    iput-boolean v1, v0, Lu/j;->i:Z

    move-object v1, p6

    iput-object v1, v0, Lu/j;->j:Lr/m;

    move v1, p7

    iput-boolean v1, v0, Lu/j;->k:Z

    move v1, p8

    iput v1, v0, Lu/j;->l:I

    move-object v1, p9

    iput-object v1, v0, Lu/j;->m:LV/c;

    move-object v1, p10

    iput-object v1, v0, Lu/j;->n:Lt/g;

    move-object v1, p11

    iput-object v1, v0, Lu/j;->o:LV/h;

    move-object v1, p12

    iput-object v1, v0, Lu/j;->p:Lt/e;

    move-object v1, p13

    iput-object v1, v0, Lu/j;->q:LD2/c;

    move/from16 v1, p14

    iput v1, v0, Lu/j;->r:I

    move/from16 v1, p15

    iput v1, v0, Lu/j;->s:I

    move/from16 v1, p16

    iput v1, v0, Lu/j;->t:I

    const/4 v1, 0x2

    invoke-direct {p0, v1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v14, p1

    check-cast v14, LJ/p;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    iget v1, v0, Lu/j;->r:I

    or-int/lit8 v1, v1, 0x1

    invoke-static {v1}, LJ/d;->Z(I)I

    move-result v15

    iget v1, v0, Lu/j;->s:I

    invoke-static {v1}, LJ/d;->Z(I)I

    move-result v16

    iget-object v11, v0, Lu/j;->o:LV/h;

    iget v1, v0, Lu/j;->t:I

    move/from16 v17, v1

    iget-object v1, v0, Lu/j;->e:LV/q;

    iget-object v2, v0, Lu/j;->f:Lu/w;

    iget-object v3, v0, Lu/j;->g:Lt/Z;

    iget-boolean v4, v0, Lu/j;->h:Z

    iget-boolean v5, v0, Lu/j;->i:Z

    iget-object v6, v0, Lu/j;->j:Lr/m;

    iget-boolean v7, v0, Lu/j;->k:Z

    iget v8, v0, Lu/j;->l:I

    iget-object v9, v0, Lu/j;->m:LV/c;

    iget-object v10, v0, Lu/j;->n:Lt/g;

    iget-object v12, v0, Lu/j;->p:Lt/e;

    iget-object v13, v0, Lu/j;->q:LD2/c;

    invoke-static/range {v1 .. v17}, Lr2/x;->a(LV/q;Lu/w;Lt/Z;ZZLr/m;ZILV/c;Lt/g;LV/h;Lt/e;LD2/c;LJ/p;III)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
