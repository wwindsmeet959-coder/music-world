.class public final synthetic LV1/E1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:I

.field public final synthetic f:D

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Z

.field public final synthetic i:Z

.field public final synthetic j:LD2/c;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;IDLjava/lang/String;ZZLD2/c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/E1;->d:Ljava/util/List;

    iput p2, p0, LV1/E1;->e:I

    iput-wide p3, p0, LV1/E1;->f:D

    iput-object p5, p0, LV1/E1;->g:Ljava/lang/String;

    iput-boolean p6, p0, LV1/E1;->h:Z

    iput-boolean p7, p0, LV1/E1;->i:Z

    iput-object p8, p0, LV1/E1;->j:LD2/c;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    check-cast p1, Lu/g;

    const-string v0, "$this$LazyColumn"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, LQ2/q;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, LQ2/q;-><init>(I)V

    iget-object v3, p0, LV1/E1;->d:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v1

    new-instance v11, LA/w;

    const/16 v2, 0xc

    invoke-direct {v11, v0, v3, v2}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    new-instance v0, LV1/e1;

    const/4 v2, 0x1

    invoke-direct {v0, v3, v2}, LV1/e1;-><init>(Ljava/util/List;I)V

    new-instance v12, LV1/Z1;

    iget-boolean v9, p0, LV1/E1;->i:Z

    iget-object v10, p0, LV1/E1;->j:LD2/c;

    iget v4, p0, LV1/E1;->e:I

    iget-wide v5, p0, LV1/E1;->f:D

    iget-object v7, p0, LV1/E1;->g:Ljava/lang/String;

    iget-boolean v8, p0, LV1/E1;->h:Z

    move-object v2, v12

    invoke-direct/range {v2 .. v10}, LV1/Z1;-><init>(Ljava/util/List;IDLjava/lang/String;ZZLD2/c;)V

    new-instance v2, LR/a;

    const v3, -0x410876af

    const/4 v4, 0x1

    invoke-direct {v2, v3, v4, v12}, LR/a;-><init>(IZLq2/e;)V

    invoke-virtual {p1, v1, v11, v0, v2}, Lu/g;->a(ILD2/c;LD2/c;LR/a;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
