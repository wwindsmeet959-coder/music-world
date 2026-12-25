.class public final synthetic LV1/K1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Lcom/ar/music/app/data/Track;

.field public final synthetic e:Lcom/ar/music/app/data/LyricsDoc;

.field public final synthetic f:Z

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:LV1/j4;

.field public final synthetic l:LV1/S2;

.field public final synthetic m:Z

.field public final synthetic n:LV/q;

.field public final synthetic o:LD2/c;

.field public final synthetic p:I

.field public final synthetic q:I


# direct methods
.method public synthetic constructor <init>(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV1/j4;LV1/S2;ZLV/q;LD2/c;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/K1;->d:Lcom/ar/music/app/data/Track;

    iput-object p2, p0, LV1/K1;->e:Lcom/ar/music/app/data/LyricsDoc;

    iput-boolean p3, p0, LV1/K1;->f:Z

    iput-object p4, p0, LV1/K1;->g:Ljava/lang/String;

    iput-object p5, p0, LV1/K1;->h:Ljava/lang/String;

    iput-object p6, p0, LV1/K1;->i:Ljava/lang/String;

    iput-object p7, p0, LV1/K1;->j:Ljava/lang/String;

    iput-object p8, p0, LV1/K1;->k:LV1/j4;

    iput-object p9, p0, LV1/K1;->l:LV1/S2;

    iput-boolean p10, p0, LV1/K1;->m:Z

    iput-object p11, p0, LV1/K1;->n:LV/q;

    iput-object p12, p0, LV1/K1;->o:LD2/c;

    iput p13, p0, LV1/K1;->p:I

    iput p14, p0, LV1/K1;->q:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v13, p1

    check-cast v13, LJ/p;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v1, v0, LV1/K1;->p:I

    or-int/lit8 v1, v1, 0x1

    invoke-static {v1}, LJ/d;->Z(I)I

    move-result v14

    iget v1, v0, LV1/K1;->q:I

    invoke-static {v1}, LJ/d;->Z(I)I

    move-result v15

    iget-object v1, v0, LV1/K1;->d:Lcom/ar/music/app/data/Track;

    iget-object v11, v0, LV1/K1;->n:LV/q;

    iget-object v12, v0, LV1/K1;->o:LD2/c;

    iget-object v2, v0, LV1/K1;->e:Lcom/ar/music/app/data/LyricsDoc;

    iget-boolean v3, v0, LV1/K1;->f:Z

    iget-object v4, v0, LV1/K1;->g:Ljava/lang/String;

    iget-object v5, v0, LV1/K1;->h:Ljava/lang/String;

    iget-object v6, v0, LV1/K1;->i:Ljava/lang/String;

    iget-object v7, v0, LV1/K1;->j:Ljava/lang/String;

    iget-object v8, v0, LV1/K1;->k:LV1/j4;

    iget-object v9, v0, LV1/K1;->l:LV1/S2;

    iget-boolean v10, v0, LV1/K1;->m:Z

    invoke-static/range {v1 .. v15}, La/a;->M(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV1/j4;LV1/S2;ZLV/q;LD2/c;LJ/p;II)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
