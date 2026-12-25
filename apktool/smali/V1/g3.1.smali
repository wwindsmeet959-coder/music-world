.class public final synthetic LV1/g3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Lcom/ar/music/app/data/Track;

.field public final synthetic e:F

.field public final synthetic f:F

.field public final synthetic g:F

.field public final synthetic h:LV/q;

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Lcom/ar/music/app/data/Track;FFFLV/q;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/g3;->d:Lcom/ar/music/app/data/Track;

    iput p2, p0, LV1/g3;->e:F

    iput p3, p0, LV1/g3;->f:F

    iput p4, p0, LV1/g3;->g:F

    iput-object p5, p0, LV1/g3;->h:LV/q;

    iput p6, p0, LV1/g3;->i:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    move-object v5, p1

    check-cast v5, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/g3;->i:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v6

    iget-object v0, p0, LV1/g3;->d:Lcom/ar/music/app/data/Track;

    iget v3, p0, LV1/g3;->g:F

    iget-object v4, p0, LV1/g3;->h:LV/q;

    iget v1, p0, LV1/g3;->e:F

    iget v2, p0, LV1/g3;->f:F

    invoke-static/range {v0 .. v6}, Lm0/d;->q(Lcom/ar/music/app/data/Track;FFFLV/q;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
