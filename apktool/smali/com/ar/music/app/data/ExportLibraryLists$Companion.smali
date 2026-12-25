.class public final Lcom/ar/music/app/data/ExportLibraryLists$Companion;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ar/music/app/data/ExportLibraryLists;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LE2/g;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/ar/music/app/data/ExportLibraryLists$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final serializer()Lkotlinx/serialization/KSerializer;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/serialization/KSerializer;"
        }
    .end annotation

    sget-object v0, Lcom/ar/music/app/data/ExportLibraryLists$$serializer;->INSTANCE:Lcom/ar/music/app/data/ExportLibraryLists$$serializer;

    return-object v0
.end method
