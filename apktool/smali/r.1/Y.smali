.class public final Lr/Y;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/p0;


# static fields
.field public static final r:Lr/a;


# instance fields
.field public q:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lr/a;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lr/Y;->r:Lr/a;

    return-void
.end method


# virtual methods
.method public final l()Ljava/lang/Object;
    .locals 1

    sget-object v0, Lr/Y;->r:Lr/a;

    return-object v0
.end method
