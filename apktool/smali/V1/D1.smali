.class public final synthetic LV1/D1;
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

.field public final synthetic i:D

.field public final synthetic j:Z

.field public final synthetic k:LD2/c;

.field public final synthetic l:LD2/a;

.field public final synthetic m:Ljava/lang/String;

.field public final synthetic n:LV/q;

.field public final synthetic o:I

.field public final synthetic p:I


# direct methods
.method public synthetic constructor <init>(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;ZLjava/lang/String;Ljava/lang/String;DZLD2/c;LD2/a;Ljava/lang/String;LV/q;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/D1;->d:Lcom/ar/music/app/data/Track;

    iput-object p2, p0, LV1/D1;->e:Lcom/ar/music/app/data/LyricsDoc;

    iput-boolean p3, p0, LV1/D1;->f:Z

    iput-object p4, p0, LV1/D1;->g:Ljava/lang/String;

    iput-object p5, p0, LV1/D1;->h:Ljava/lang/String;

    iput-wide p6, p0, LV1/D1;->i:D

    iput-boolean p8, p0, LV1/D1;->j:Z

    iput-object p9, p0, LV1/D1;->k:LD2/c;

    iput-object p10, p0, LV1/D1;->l:LD2/a;

    iput-object p11, p0, LV1/D1;->m:Ljava/lang/String;

    iput-object p12, p0, LV1/D1;->n:LV/q;

    iput p13, p0, LV1/D1;->o:I

    iput p14, p0, LV1/D1;->p:I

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

    iget v1, v0, LV1/D1;->o:I

    or-int/lit8 v1, v1, 0x1

    invoke-static {v1}, LJ/d;->Z(I)I

    move-result v14

    iget v1, v0, LV1/D1;->p:I

    invoke-static {v1}, LJ/d;->Z(I)I

    move-result v15

    iget-object v1, v0, LV1/D1;->d:Lcom/ar/music/app/data/Track;

    iget-object v11, v0, LV1/D1;->m:Ljava/lang/String;

    iget-object v12, v0, LV1/D1;->n:LV/q;

    iget-object v2, v0, LV1/D1;->e:Lcom/ar/music/app/data/LyricsDoc;

    iget-boolean v3, v0, LV1/D1;->f:Z

    iget-object v4, v0, LV1/D1;->g:Ljava/lang/String;

    iget-object v5, v0, LV1/D1;->h:Ljava/lang/String;

    iget-wide v6, v0, LV1/D1;->i:D

    iget-boolean v8, v0, LV1/D1;->j:Z

    iget-object v9, v0, LV1/D1;->k:LD2/c;

    iget-object v10, v0, LV1/D1;->l:LD2/a;

    invoke-static/range {v1 .. v15}, La/a;->O(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;ZLjava/lang/String;Ljava/lang/String;DZLD2/c;LD2/a;Ljava/lang/String;LV/q;LJ/p;II)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
