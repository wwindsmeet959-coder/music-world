.class public final synthetic LV1/d3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Lcom/ar/music/app/data/Track;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Z

.field public final synthetic g:LV/q;

.field public final synthetic h:F

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Lcom/ar/music/app/data/Track;Ljava/lang/String;ZLV/q;FI)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/d3;->d:Lcom/ar/music/app/data/Track;

    iput-object p2, p0, LV1/d3;->e:Ljava/lang/String;

    iput-boolean p3, p0, LV1/d3;->f:Z

    iput-object p4, p0, LV1/d3;->g:LV/q;

    iput p5, p0, LV1/d3;->h:F

    iput p6, p0, LV1/d3;->i:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    move-object v5, p1

    check-cast v5, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/d3;->i:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v6

    iget-object v0, p0, LV1/d3;->d:Lcom/ar/music/app/data/Track;

    iget-object v3, p0, LV1/d3;->g:LV/q;

    iget v4, p0, LV1/d3;->h:F

    iget-object v1, p0, LV1/d3;->e:Ljava/lang/String;

    iget-boolean v2, p0, LV1/d3;->f:Z

    invoke-static/range {v0 .. v6}, Lm0/d;->g(Lcom/ar/music/app/data/Track;Ljava/lang/String;ZLV/q;FLJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
