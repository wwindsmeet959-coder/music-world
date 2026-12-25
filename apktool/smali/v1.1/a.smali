.class public abstract Lv1/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final endVersion:I

.field public final startVersion:I


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    iput v0, p0, Lv1/a;->startVersion:I

    const/4 v0, 0x2

    iput v0, p0, Lv1/a;->endVersion:I

    return-void
.end method


# virtual methods
.method public abstract migrate(Ly1/a;)V
.end method
