.class public final synthetic LV1/F1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Lcom/ar/music/app/data/Track;

.field public final synthetic e:Lcom/ar/music/app/data/LyricsDoc;

.field public final synthetic f:Ljava/util/List;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:D

.field public final synthetic i:Z

.field public final synthetic j:LD2/c;

.field public final synthetic k:Z

.field public final synthetic l:LV/q;

.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;Ljava/util/List;Ljava/lang/String;DZLD2/c;ZLV/q;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/F1;->d:Lcom/ar/music/app/data/Track;

    iput-object p2, p0, LV1/F1;->e:Lcom/ar/music/app/data/LyricsDoc;

    iput-object p3, p0, LV1/F1;->f:Ljava/util/List;

    iput-object p4, p0, LV1/F1;->g:Ljava/lang/String;

    iput-wide p5, p0, LV1/F1;->h:D

    iput-boolean p7, p0, LV1/F1;->i:Z

    iput-object p8, p0, LV1/F1;->j:LD2/c;

    iput-boolean p9, p0, LV1/F1;->k:Z

    iput-object p10, p0, LV1/F1;->l:LV/q;

    iput p11, p0, LV1/F1;->m:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    move-object v10, p1

    check-cast v10, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/F1;->m:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v11

    iget-object v0, p0, LV1/F1;->d:Lcom/ar/music/app/data/Track;

    iget-boolean v8, p0, LV1/F1;->k:Z

    iget-object v9, p0, LV1/F1;->l:LV/q;

    iget-object v1, p0, LV1/F1;->e:Lcom/ar/music/app/data/LyricsDoc;

    iget-object v2, p0, LV1/F1;->f:Ljava/util/List;

    iget-object v3, p0, LV1/F1;->g:Ljava/lang/String;

    iget-wide v4, p0, LV1/F1;->h:D

    iget-boolean v6, p0, LV1/F1;->i:Z

    iget-object v7, p0, LV1/F1;->j:LD2/c;

    invoke-static/range {v0 .. v11}, La/a;->R(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/data/LyricsDoc;Ljava/util/List;Ljava/lang/String;DZLD2/c;ZLV/q;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
