.class public final synthetic LV1/X3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:LD2/c;

.field public final synthetic e:F


# direct methods
.method public synthetic constructor <init>(LD2/c;F)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/X3;->d:LD2/c;

    iput p2, p0, LV1/X3;->e:F

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LV1/X3;->e:F

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    iget-object v1, p0, LV1/X3;->d:LD2/c;

    invoke-interface {v1, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0
.end method
